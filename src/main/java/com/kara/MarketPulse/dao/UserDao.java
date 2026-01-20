package com.kara.MarketPulse.dao;

import com.kara.MarketPulse.model.BaseUser;
import lombok.Getter;
import org.springframework.stereotype.Repository;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class UserDao {
    @Getter
    private static final Map<String, BaseUser> userMap = new ConcurrentHashMap<>();
}
