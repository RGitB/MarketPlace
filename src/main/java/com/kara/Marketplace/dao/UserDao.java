package com.kara.Marketplace.dao;

import com.kara.Marketplace.model.BaseUser;
import lombok.Getter;
import org.springframework.stereotype.Repository;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class UserDao {
    @Getter
    private static final Map<String, BaseUser> userMap = new ConcurrentHashMap<>();
}
