package com.epam.ecommerce.application;

import com.epam.ecommerce.user.model.Role;

public class RoleFactory {

    public static Controller getController(Role role){
        return switch(role){
            case ADMIN-> new AdminController();
            case USER-> new UserController();
        };
    }
}
