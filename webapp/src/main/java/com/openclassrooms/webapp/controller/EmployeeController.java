package com.openclassrooms.webapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import com.openclassrooms.webapp.model.Employee;
import com.openclassrooms.webapp.service.EmployeeService;



@Controller
public class EmployeeController {
    
    private final EmployeeService employeeService;
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    /**
     * Méthode pour afficher la page d'accueil avec la liste des employés
     * @param model
     * @return
     */
    @GetMapping("/")
    public String home(Model model) {
        Iterable<Employee> listEmployees = employeeService.getAllEmployees();
        model.addAttribute("listEmployees", listEmployees);
        model.addAttribute("employee", new Employee()); // nécessaire pour le formulaire
        return "home";
    }
    
    /**
     * Méthode pour supprimer un employé
     * @param id
     * @return
     */
    @GetMapping("/deleteEmployee/{id}")
    public ModelAndView deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return new ModelAndView("redirect:/");
    }

    /**
     * Méthode pour enregistrer un employé
     * @param employee
     * @return
     */
    @PostMapping("/saveEmployee")
    public ModelAndView saveEmployee(@ModelAttribute Employee employee) {
        employeeService.saveEmployee(employee);
        return new ModelAndView("redirect:/");
    }
    

}
