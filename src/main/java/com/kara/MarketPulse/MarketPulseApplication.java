package com.kara.MarketPulse;

import com.kara.MarketPulse.dao.UserDao;
import com.kara.MarketPulse.model.Admin;
import com.kara.MarketPulse.model.BaseUser;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Map;

@SpringBootApplication
public class MarketPulseApplication {


    public static void main(String[] args) {
        SpringApplication.run(MarketPulseApplication.class, args);
    }

    @Bean
    public CommandLineRunner init() {
        return arg-> {
            BaseUser adminUser = this.createAdminUser();
            Map<String, BaseUser> userDao = UserDao.getUserMap();
            userDao.put(adminUser.getUserName(), adminUser);
        };
    }
    private Admin createAdminUser() {
        return Admin.builder()
                .name("rahul")
                .id(1)
                .userName("admin")
                .password("test")
                .emailId("rahul07.bhandari@gmail.com")
                .phone("204-869-6659")
                .permissionsMap(Map.of("AdminAccess", true))
                .build();
    }

}
