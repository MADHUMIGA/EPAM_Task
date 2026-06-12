package com.epam.ecommerce.application;

import com.epam.ecommerce.user.model.User;

public interface Controller {
    void handleUserSession(User user);
}
