package com.kara.MarketPulse.controller;

import com.kara.MarketPulse.dao.UserDao;
import com.kara.MarketPulse.model.BaseUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class LoginController {

    @GetMapping("/login")
    public BaseUser login(String username, String password) {
        return UserDao.getUserMap().get("admin");
    }

}
