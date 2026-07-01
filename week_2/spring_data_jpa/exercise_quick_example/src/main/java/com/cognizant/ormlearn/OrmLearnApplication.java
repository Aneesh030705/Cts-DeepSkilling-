package com.cognizant.ormlearn;
import com.cognizant.ormlearn.service.CountryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@SpringBootApplication
public class OrmLearnApplication implements CommandLineRunner {
    private static final Logger LOGGER = LoggerFactory.getLogger(OrmLearnApplication.class);
    @Autowired private CountryService countryService;
    public static void main(String[] args) { SpringApplication.run(OrmLearnApplication.class, args); }
    @Override public void run(String... args) {
        LOGGER.info("START");
        countryService.getAllCountries().forEach(c -> LOGGER.debug("{}", c));
        LOGGER.info("END");
    }
}
