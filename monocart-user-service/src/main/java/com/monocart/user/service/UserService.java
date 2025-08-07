package com.monocart.user.service;

import com.monocart.user.entity.User;
import java.util.List;

public interface UserService {
    User create(User user);
    List<User> getAll();
}
