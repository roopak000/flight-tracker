package com.tka.flight_tracker.controllerAspect;

import java.time.LocalDateTime;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class MyAspects {

//	// Before advice to log before method execution
//	@Before("execution(* com.tka.flight_tracker.controller.*.*(..))")
//	public void logBefore() {
//		System.err.println("Executing before the method");
//		LocalDateTime now = LocalDateTime.now();
//		System.err.println("Current Date and Time: " + now);
//	}
//	
//	// After advice to log after method execution
//	@After("execution(* com.tka.flight_tracker.controller.*.*(..))")
//	public void logAfter() {
//		System.err.println("Executing after the method");
//		LocalDateTime now = LocalDateTime.now();
//		System.err.println("Current Date and Time: " + now);
//	}
	
	
	// Around advice to log before and after method execution
	@Around("execution(* com.tka.flight_tracker.controller.*.*(..))")
	public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
		System.err.println("Executing around the method");
		LocalDateTime now = LocalDateTime.now();
		System.err.println("Current Date and Time: " + now);
		
		Object result = joinPoint.proceed(); // Proceed with the original method call
		
		System.err.println("Method executed successfully");
		System.err.println("Current Date and Time: " + LocalDateTime.now());
		return result; // Return the result of the original method call
	}
}
