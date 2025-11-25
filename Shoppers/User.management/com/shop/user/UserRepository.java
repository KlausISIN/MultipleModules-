package com.shop.user;

import java.util.ArrayList;
import java.util.List;

public class UserRepository {
    private final List<User> users = new ArrayList<>();
    private long nextId = 1;

    public User addUser(String name, String email) {
        User user = new User(nextId++, name, email);
        users.add(user);
        return user;
    }
    public List<User> getAllUsers() {
        return List.copyOf(users);
    }
}
