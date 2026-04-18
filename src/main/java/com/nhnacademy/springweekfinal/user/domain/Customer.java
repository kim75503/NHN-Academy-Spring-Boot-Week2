package com.nhnacademy.springweekfinal.user.domain;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ROLE_USER")
public class Customer extends User {

    public Customer() {
        super();
    }

    public Customer(String loginId, String userName, String userPassword) {
        super(loginId, userName, userPassword);
    }

    @Override
    public String getRole() {
        return "ROLE_USER";
    }
}
