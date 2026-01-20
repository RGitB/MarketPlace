package com.kara.MarketPulse.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;
import java.util.Map;

@Getter
@Setter
@SuperBuilder
public abstract class BaseUser implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Map of permissions user may have
    private Map<String, Boolean> permissionsMap;

    private String userName;
    private String password;
    private String name;
    private String emailId;
    private String phone;



}
