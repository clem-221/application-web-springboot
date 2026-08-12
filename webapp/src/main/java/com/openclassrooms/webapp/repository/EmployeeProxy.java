package com.openclassrooms.webapp.repository;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.openclassrooms.webapp.configuration.CustomProperties;
import com.openclassrooms.webapp.model.Employee;

import lombok.extern.slf4j.Slf4j; 

@Slf4j // Annotation Lombok pour générer un logger pour la classe
@Component
public class EmployeeProxy {
    
    private final CustomProperties customProperties;

    public EmployeeProxy(CustomProperties customProperties) {
        this.customProperties = customProperties;
    }

    /**
     * Obtenir un employé par son ID
     * @param id l'ID de l'employé
     * @return l'employé correspondant à l'ID
     */
    public Employee getEmployee(final int id) {
        String baseApiUrl = customProperties.getApiUrl(); // Récupère l'URL de base de l'API à partir des propriétés personnalisées
        String getEmployeeUrl = baseApiUrl + "/employees/" + id; // Construit l'URL complète pour obtenir un employé par son ID

        RestTemplate restTemplate = new RestTemplate(); // Crée une instance de RestTemplate pour effectuer la requête HTTP
        ResponseEntity<Employee> response = restTemplate.exchange( // Effectue la requête HTTP GET pour obtenir un employé par son ID
            getEmployeeUrl, 
            HttpMethod.GET, 
            null, // Pas de corps de requête pour une requête GET
            Employee.class // Spécifie le type de retour attendu (Employee) pour la désérialisation de la réponse
        );

        log.debug("Obtenir un employé par son ID : " + response.getStatusCode().toString()); // Log le code de statut de la réponse pour le débogage

        return response.getBody();
    }

    /**
     * Obtenir la liste des employés
     * @return un iterable des employés
     */

    public Iterable<Employee> getEmployees() {
        String baseApiUrl = customProperties.getApiUrl(); // Récupère l'URL de base de l'API à partir des propriétés personnalisées
        String getEmployeesUrl = baseApiUrl + "/employees"; // Construit l'URL complète pour obtenir la liste des employés

        RestTemplate restTemplate = new RestTemplate(); // Crée une instance de RestTemplate pour effectuer la requête HTTP
        ResponseEntity<Iterable<Employee>> response = restTemplate.exchange( // Effectue la requête HTTP GET pour obtenir la liste des employés
            getEmployeesUrl, 
            HttpMethod.GET, 
            null, // Pas de corps de requête pour une requête GET
            new ParameterizedTypeReference<Iterable<Employee>>() {} // Spécifie le type de retour attendu (Iterable<Employee>) pour la désérialisation de la réponse
        );

        log.debug("Obtenir la liste des employés : " + response.getStatusCode().toString()); // Log le code de statut de la réponse pour le débogage

        return response.getBody();
    }

    /**
     * Créer un nouvel employé
     * @param employee l'employé à créer
     * @return l'employé créé
     */

    public Employee createEmployee(Employee employee) {
        String baseApiUrl = customProperties.getApiUrl(); // Récupère l'URL de base de l'API à partir des propriétés personnalisées
        String createEmployeeUrl = baseApiUrl + "/employees"; // Construit l'URL complète pour créer un nouvel employé

        RestTemplate restTemplate = new RestTemplate(); // Crée une instance de RestTemplate pour effectuer la requête HTTP
        HttpEntity<Employee> request = new HttpEntity<>(employee); // Crée un HttpEntity contenant l'employé à créer pour l'envoyer dans le corps de la requête
        ResponseEntity<Employee> response = restTemplate.exchange( // Effectue la requête HTTP POST pour créer un nouvel employé
            createEmployeeUrl, 
            HttpMethod.POST,
            request, // Contient l'employé à créer dans le corps de la requête
            Employee.class // Spécifie le type de retour attendu (Employee) pour la désérialisation de la réponse
        );

        log.debug("Créer un nouvel employé : " + response.getStatusCode().toString()); // Log le code de statut de la réponse pour le débogage

        return response.getBody();
    }

    /**
     * Mettre à jour un employé existant
     * @param employee l'employé à mettre à jour
     * @return l'employé mis à jour
     */

    public Employee updateEmployee(Employee employee) {
        String baseApiUrl = customProperties.getApiUrl(); 
        String updateEmployeeUrl = baseApiUrl + "/employees/" + employee.getId(); 

        RestTemplate restTemplate = new RestTemplate(); 
        HttpEntity<Employee> request = new HttpEntity<>(employee); 
        ResponseEntity<Employee> response = restTemplate.exchange( // Effectue la requête HTTP PUT pour mettre à jour un employé existant
            updateEmployeeUrl, 
            HttpMethod.PUT,
            request, // Contient l'employé à mettre à jour dans le corps de la requête
            Employee.class // Spécifie le type de retour attendu (Employee) pour la désérialisation de la réponse
        );

        log.debug("Mettre à jour un employé existant : " + response.getStatusCode().toString()); // Log le code de statut de la réponse pour le débogage

        return response.getBody();
    }

    /**
     * Supprimer un employé existant
     * @param employeeId l'ID de l'employé à supprimer
     */
    public void deleteEmployee(Integer employeeId) {
        String baseApiUrl = customProperties.getApiUrl(); 
        String deleteEmployeeUrl = baseApiUrl + "/employees/" + employeeId; 

        RestTemplate restTemplate = new RestTemplate(); 
        ResponseEntity<Void> response = restTemplate.exchange( // Effectue la requête HTTP DELETE pour supprimer un employé existant
            deleteEmployeeUrl, 
            HttpMethod.DELETE,
            null, // Pas de corps de requête pour une requête DELETE
            Void.class // Spécifie le type de retour attendu (Void) pour la désérialisation de la réponse
        );

        log.debug("Supprimer un employé existant : " + response.getStatusCode().toString()); // Log le code de statut de la réponse pour le débogage
    }
}
