package com.doaatawfik.log;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class DevLogger {

    private final Logger logger = LoggerFactory.getLogger(DevLogger.class);

    @PostConstruct
    public void info() {
        logger.info("Dev_Env logger initialized........");
    }
}
