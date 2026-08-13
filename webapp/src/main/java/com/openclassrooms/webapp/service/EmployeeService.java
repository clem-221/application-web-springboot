package com.openclassrooms.webapp.service;

import org.springframework.stereotype.Service;

import com.openclassrooms.webapp.model.Employee;
import com.openclassrooms.webapp.repository.EmployeeProxy;

import lombok.Data;

@Data
@Service
public class EmployeeService {
    
    private final EmployeeProxy employeeProxy;
    public EmployeeService(EmployeeProxy employeeProxy) {
        this.employeeProxy = employeeProxy;
    }

    /**
     * Récupère un employé par son ID
     * @param id
     * @return
     */
    public Employee getEmployeeById(final Long id) {
        return employeeProxy.getEmployee(id);
    }

    /**
     * Récupère tous les employés
     * @return
     */
    public Iterable<Employee> getAllEmployees() {
        return employeeProxy.getEmployees();
    }

    /**
     * Supprime un employé par son ID
     * @param id
     */
    public void deleteEmployee(Long id) {
        employeeProxy.deleteEmployee(id);
    }

    /**
     * Enregistre un employé (création ou mise à jour)
     * @param employee
     * @return
     */
    public Employee saveEmployee(Employee employee) {
        Employee savedEmployee;
        
        //Règle de gestion : le nom de famille doit être en majuscule
        employee.setLastName(employee.getLastName().toUpperCase());

        if (employee.getId() == null) {
            savedEmployee = employeeProxy.createEmployee(employee); // Si l'ID est null, on crée un nouvel employé
        } else {
            savedEmployee = employeeProxy.updateEmployee(employee); // Sinon, on met à jour l'employé existant
        }

        return savedEmployee;
    }
}
