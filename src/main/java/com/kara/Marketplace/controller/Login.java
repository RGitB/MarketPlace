package com.kara.Marketplace.controller;

import com.kara.Marketplace.dao.UserDao;
import com.kara.Marketplace.model.BaseUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class Login {

    @GetMapping("/login")
    public BaseUser login(String username, String password) {
        return UserDao.getUserMap().get("admin");
    }

}
