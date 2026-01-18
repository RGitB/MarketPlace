package com.kara.Marketplace.dao;


import lombok.Getter;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class StockDao {
    @Getter
    private static final Map<String, String> stockMap = new HashMap<>();
}
