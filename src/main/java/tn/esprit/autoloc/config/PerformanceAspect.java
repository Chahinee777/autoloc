package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class PerformanceAspect {

    private static final long SEUIL_MS = 1000;

    /** Q2 : mesure le temps d'exécution de chaque méthode du package service. */
    @Around("execution(* tn.esprit.autoloc.service.*.*(..))")
    public Object mesurerTempsExecution(ProceedingJoinPoint pjp) throws Throwable {
        String methode = pjp.getSignature().getName();
        long debut = System.currentTimeMillis();
        try {
            return pjp.proceed();   // retourne le résultat de la méthode interceptée
        } finally {
            long duree = System.currentTimeMillis() - debut;
            log.info("[AOP-PERF] {}() exécutée en {} ms", methode, duree);
            if (duree > SEUIL_MS) {
                log.warn("[AOP-PERF] ATTENTION : {}() est lente ({} ms > {} ms)",
                        methode, duree, SEUIL_MS);
            }
        }
    }
}