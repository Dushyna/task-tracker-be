package de.upteams.tasktracker.logging;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

/**
 * Class that contains pointcuts and advices for AOP-logging
 */
@Slf4j
@Aspect
@Component
public class AspectLogging {

    /**
     * Pointcut for all methods of all services inside the application package
     */
    @Pointcut("execution(* de.upteams.tasktracker..*Service*.*(..))")
    public void allServiceMethods() {
    }

    /**
     * Advice that executed before all services methods
     *
     * @param joinPoint instance that contains information about called method
     */
    @Before("allServiceMethods()")
    public void beforeAllServiceMethods(JoinPoint joinPoint) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        log.info("Method {} of the class {} called with arguments: {}.", methodName, className, args);
    }

    /**
     * Advice that executed after all services methods
     *
     * @param joinPoint instance that contains information about called method
     */
    @After("allServiceMethods()")
    public void afterAllServiceMethods(JoinPoint joinPoint) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        log.info("Method {} of the class {} finished its job.", methodName, className);
    }

    /**
     * Advice that executed when service method successfully returns a result
     *
     * @param joinPoint instance that contains information about called method
     * @param result    result returned by method
     */
    @AfterReturning(pointcut = "allServiceMethods()", returning = "result")
    public void afterReturningForAllServiceMethods(JoinPoint joinPoint, Object result) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        log.info("Method {} of the class {} successfully returned result: {}.", methodName, className, result);
    }

    /**
     * Advice that executed when service method throws an exception
     *
     * @param joinPoint instance that contains information about called method
     * @param e         exception threw by method
     */
    @AfterThrowing(pointcut = "allServiceMethods()", throwing = "e")
    public void afterThrowingForAllServiceMethods(JoinPoint joinPoint, Exception e) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        log.warn("Method {} of the class {} threw {} with message: {}.",
                methodName, className, e.getClass().getSimpleName(), e.getMessage());
    }
}
