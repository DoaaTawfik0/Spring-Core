package com.doaatawfik.log;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("prod")
public class ProdLogger {

    private final Logger logger = LoggerFactory.getLogger(ProdLogger.class);

    @PostConstruct
    public void info() {
        logger.info("Prod_Env logger initialized........");
    }
}