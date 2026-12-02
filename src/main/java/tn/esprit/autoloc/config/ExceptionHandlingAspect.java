package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class ExceptionHandlingAspect {

    /** Q3 : intercepte toutes les exceptions levées par les méthodes du package service. */
    @AfterThrowing(
            pointcut = "execution(* tn.esprit.autoloc.service.*.*(..))",
            throwing = "ex")
    public void logException(JoinPoint joinPoint, Throwable ex) {
        log.error("[AOP-EXCEPTION] Méthode : {} | Type : {} | Message : {}",
                joinPoint.getSignature().getName(),
                ex.getClass().getName(),
                ex.getMessage());
    }
}