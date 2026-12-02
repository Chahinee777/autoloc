package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    /** Q1 : avant chaque méthode de la couche service. */
    @Before("execution(* tn.esprit.autoloc.service.*.*(..))")
    public void logAvantMethode(JoinPoint joinPoint) {
        log.info("[AOP-BEFORE] Méthode appelée : {} | Paramètres : {}",
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));
    }

    /** Q1 : après chaque méthode de la couche service. */
    @After("execution(* tn.esprit.autoloc.service.*.*(..))")
    public void logApresMethode(JoinPoint joinPoint) {
        log.info("[AOP-AFTER] Fin de l'exécution de la méthode : {}",
                joinPoint.getSignature().getName());
    }
}