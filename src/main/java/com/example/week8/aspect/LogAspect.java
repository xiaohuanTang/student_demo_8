package com.example.week8.aspect;
import com.example.week8.annotation.OperationLog;
import com.example.week8.entity.OperationLogEntity;
import com.example.week8.service.OperationLogService;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.util.Arrays;
@Aspect
@Component
public class LogAspect {
    private final OperationLogService operationLogService;
    public LogAspect(OperationLogService operationLogService) { this.operationLogService = operationLogService; }
    @Around("@annotation(com.example.week8.annotation.OperationLog)")
    public Object recordLog(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        OperationLogEntity log = new OperationLogEntity();
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        OperationLog annotation = method.getAnnotation(OperationLog.class);
        log.setOperation(annotation.value());
        log.setMethodName(joinPoint.getSignature().getDeclaringTypeName() + "." + joinPoint.getSignature().getName());
        log.setRequestArgs(Arrays.toString(joinPoint.getArgs()));
        log.setCreateTime(LocalDateTime.now());
        try {
            Object result = joinPoint.proceed();
            log.setResultStatus("SUCCESS");
            return result;
        } catch (Throwable e) {
            log.setResultStatus("FAIL");
            log.setErrorMessage(e.getMessage());
            throw e;
        } finally {
            log.setCostTime(System.currentTimeMillis() - start);
            operationLogService.save(log);
        }
    }
}
