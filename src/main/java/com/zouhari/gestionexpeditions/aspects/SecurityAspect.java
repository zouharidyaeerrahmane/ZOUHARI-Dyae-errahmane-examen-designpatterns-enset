package com.zouhari.gestionexpeditions.aspects;

import com.zouhari.gestionexpeditions.security.Role;
import com.zouhari.gestionexpeditions.security.SecurityContext;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 */
@Aspect
public class SecurityAspect {

    @Pointcut(
            "execution(* com.zouhari.gestionexpeditions.model.Expedition.expedier(..))"
                    + " || "
                    + "execution(* com.zouhari.gestionexpeditions.model.Expedition.confirmerLivraison(..))"
    )
    public void operationsSensibles() {
    }

    @Before("operationsSensibles()")
    public void verifierAcces() {

        if (SecurityContext.getRole() != Role.AGENT) {
            throw new SecurityException(
                    "Acces refuse : role AGENT obligatoire"
            );
        }
    }
}