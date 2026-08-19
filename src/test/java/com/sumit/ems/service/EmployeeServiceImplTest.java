package com.sumit.ems.service;

import com.sumit.ems.entity.Employee;
import com.sumit.ems.exception.EmployeeNotFoundException;
import com.sumit.ems.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    private Employee employee;

    @BeforeEach
    void setUp() {
        employee = new Employee(1L, "Sumit", "Krishna", "sumit@example.com", "Engineering", 55000.0);
    }

    @Test
    void createEmployee_savesAndReturnsEmployee_whenEmailIsUnique() {
        when(employeeRepository.findByEmail(employee.getEmail())).thenReturn(Optional.empty());
        when(employeeRepository.save(employee)).thenReturn(employee);

        Employee result = employeeService.createEmployee(employee);

        assertEquals("Sumit", result.getFirstName());
        verify(employeeRepository, times(1)).save(employee);
    }

    @Test
    void createEmployee_throwsException_whenEmailAlreadyExists() {
        when(employeeRepository.findByEmail(employee.getEmail())).thenReturn(Optional.of(employee));

        assertThrows(IllegalArgumentException.class, () -> employeeService.createEmployee(employee));
        verify(employeeRepository, never()).save(any());
    }

    @Test
    void getEmployeeById_returnsEmployee_whenFound() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

        Employee result = employeeService.getEmployeeById(1L);

        assertEquals(employee.getEmail(), result.getEmail());
    }

    @Test
    void getEmployeeById_throwsNotFoundException_whenMissing() {
        when(employeeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EmployeeNotFoundException.class, () -> employeeService.getEmployeeById(99L));
    }

    @Test
    void getAllEmployees_returnsListOfEmployees() {
        Employee second = new Employee(2L, "Ravi", "Kumar", "ravi@example.com", "Sales", 40000.0);
        when(employeeRepository.findAll()).thenReturn(Arrays.asList(employee, second));

        List<Employee> result = employeeService.getAllEmployees();

        assertEquals(2, result.size());
    }

    @Test
    void updateEmployee_updatesAndReturnsEmployee_whenFound() {
        Employee updatedDetails = new Employee(null, "Sumit", "K.", "sumit.new@example.com", "Engineering", 60000.0);

        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));
        when(employeeRepository.save(any(Employee.class))).thenAnswer(inv -> inv.getArgument(0));

        Employee result = employeeService.updateEmployee(1L, updatedDetails);

        assertEquals("sumit.new@example.com", result.getEmail());
        assertEquals(60000.0, result.getSalary());
    }

    @Test
    void deleteEmployee_deletesEmployee_whenFound() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

        employeeService.deleteEmployee(1L);

        verify(employeeRepository, times(1)).delete(employee);
    }

    @Test
    void deleteEmployee_throwsNotFoundException_whenMissing() {
        when(employeeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EmployeeNotFoundException.class, () -> employeeService.deleteEmployee(99L));
        verify(employeeRepository, never()).delete(any());
    }
}
