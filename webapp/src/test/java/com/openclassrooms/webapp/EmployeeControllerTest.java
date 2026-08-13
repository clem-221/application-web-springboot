package com.openclassrooms.webapp;

import static org.hamcrest.CoreMatchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get; // Importation de la méthode get() pour effectuer des requêtes GET dans les tests
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print; // Importation de la méthode print() pour afficher les résultats des tests dans la console
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content; // Importation de la méthode content() pour vérifier le contenu de la réponse dans les tests
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status; //  
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view; // Importation de la méthode view() pour vérifier le nom de la vue retournée dans les tests

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc; // Importation de l'annotation @AutoConfigureMockMvc pour configurer automatiquement MockMvc dans les tests
import org.springframework.test.web.servlet.MockMvc; // Importation de la classe MockMvc pour effectuer des requêtes HTTP dans les tests

@SpringBootTest
@AutoConfigureMockMvc
public class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    /**
     * Test pour vérifier que la page d'accueil est accessible et contient le nom de l'employé "Laurent"
     * @throws Exception
     */
    @Test
    public void testGetEmployees() throws Exception {
        mockMvc.perform(get("/")) // Effectue une requête GET sur l'URL "/"
                .andExpect(status().isOk())
                .andDo(print())
                .andExpect(view().name("home")) // Vérifie que la vue retournée est "home"
                .andExpect(content().string(containsString("Laurent"))); // Vérifie que le contenu de la réponse contient le nom "Laurent"
    }
}
