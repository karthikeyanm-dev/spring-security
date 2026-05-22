package com.karthi.jobaop9.aop;

import com.karthi.jobaop9.model.JobModel;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);


    @Pointcut("execution(* com.karthi.jobaop9.service.AllService.*(..))")
    public void allServiceMethod() {}


    @Before("allServiceMethod()")
    public void logEntry( JoinPoint joinPoint ) {
        String className = joinPoint.getSignature().getDeclaringTypeName();
        String methodName = joinPoint.getSignature().getName();
//        Object[] objects = joinPoint.getArgs();
//        log.info(objects[0].toString());
        log.info("==> Entering to:  {}.{}()", className, methodName);
    }

    @After("allServiceMethod())")
    public void logExit(JoinPoint joinPoint) {
        String className = joinPoint.getSignature().getDeclaringTypeName();
        String methodName = joinPoint.getSignature().getName();
//        Object[] objects = joinPoint.getArgs();
        log.info("<== Exit from:  {}.{}()", className, methodName);
    }


    @AfterReturning(pointcut = "allServiceMethod()", returning = "job")
    public void afterReturningLog(JoinPoint joinPoint,  Object job) {
        String className = joinPoint.getSignature().getDeclaringTypeName();
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();

        log.info("==> After Returning to:  {}.{}()", className, methodName);
        log.info("==> The Return Data is : " + job);
    }

    @AfterThrowing(pointcut = "allServiceMethod()", throwing = "ex")
    public void afterException(JoinPoint joinPoint, Exception ex) {
        String className = joinPoint.getSignature().getDeclaringTypeName();
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        log.info("==> After Exception from :  {}.{}()", className, methodName);
        log.error("==> The Exception is : " + ex);
    }
}

