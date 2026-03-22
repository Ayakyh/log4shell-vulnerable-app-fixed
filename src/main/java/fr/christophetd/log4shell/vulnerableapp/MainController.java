package fr.christophetd.log4shell.vulnerableapp;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@RestController
public class MainController {

    private static final Logger logger = LogManager.getLogger("HelloWorld");

    @GetMapping("/")
    public String index(@RequestHeader("X-Api-Version") String apiVersion) {
        logger.info("Received a request for API version {}", apiVersion);
        //Fix 1 : On change cette ligne parce que la concaténation directe dans un appel de log est moins propre et moins maintenable que l’utilisation des placeholders du framework de logging. Avec logger.info("... {}", apiVersion), le code est plus lisible, plus standard, et conforme aux bonnes pratiques détectées par SonarQube.
        return "Hello, world!";
    }

}