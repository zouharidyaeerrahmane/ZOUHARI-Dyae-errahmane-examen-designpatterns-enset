package com.zouhari.gestionexpeditions.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.annotation.DeclarePrecedence;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 */
@Aspect
@DeclarePrecedence("LoggingAspect, SecurityAspect")
public class LoggingAspect {

    @Pointcut("execution(* com.zouhari.gestionexpeditions.model..*.*(..))")
    public void methodesModele() {
    }

    @Around("methodesModele()")
    public Object journaliser(ProceedingJoinPoint joinPoint)
            throws Throwable {

        String methode = joinPoint.getSignature().toShortString();

        try {
            Object resultat = joinPoint.proceed();

            System.out.println("[LOG] " + methode + " : SUCCES");

            return resultat;

        } catch (Throwable e) {
            System.out.println("[LOG] " + methode
                    + " : EXCEPTION - " + e.getMessage());

            throw e;
        }
    }
}