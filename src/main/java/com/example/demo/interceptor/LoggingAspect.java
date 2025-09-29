package com.example.demo.interceptor;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {
    private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

    @Around("within(@org.springframework.web.bind.annotation.RestController *)")
    public Object logAround(ProceedingJoinPoint pjp) throws Throwable {
        long start = System.currentTimeMillis();
        String sig = pjp.getSignature().toShortString();
        Object[] args = pjp.getArgs();

        log.info(">> {} args={}", sig, Arrays.toString(args));
        try {
            Object ret = pjp.proceed();
            long ms = System.currentTimeMillis() - start;
            log.info("<< {} took={}ms", sig, ms);
            return ret;
        } catch (Throwable t) {
            long ms = System.currentTimeMillis() - start;
            log.error("!! {} failed after {}ms : {}", sig, ms, t.toString());
            throw t;
        }
    }
}
