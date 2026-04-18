package com.nhnacademy.springweekfinal.user.domain;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ROLE_ADMIN")
public class CSStaff extends User {

    public CSStaff() {
        super();
    }

    public CSStaff(String loginId, String userName, String userPassword) {
        super(loginId, userName, userPassword);
    }

    @Override
    public String getRole() {
        return "ROLE_ADMIN";
    }
}
