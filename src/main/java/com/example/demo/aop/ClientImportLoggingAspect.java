package com.example.demo.aop;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;


@Aspect
@Component
public class ClientImportLoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(ClientImportLoggingAspect.class);

    @After("execution(* com.example.demo.service.importService.ClientImportService.processClient(..)) && args(oldClientDto)")
    public void logSuccess(Object oldClientDto) {
        String guid = ((com.example.demo.dto.oldClient.OldClientDto) oldClientDto).getGuid();
        logger.info("Клиент успешно обработан: GUID={}", guid);
    }

    @AfterThrowing(
            pointcut = "execution(* com.example.demo.service.importService.ClientImportService.processClient(..)) && args(oldClientDto)",
            throwing = "ex"
    )
    public void logError(Object oldClientDto, Throwable ex) {
        logger.error("Ошибка при обработке клиента {}: {}", oldClientDto, ex.getMessage());
    }

}
