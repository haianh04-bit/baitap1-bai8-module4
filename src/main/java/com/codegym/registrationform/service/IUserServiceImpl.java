package com.codegym.registrationform.service;

import com.codegym.registrationform.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
@Service
public class IUserServiceImpl implements IUserService {
    private final List<User> users = new ArrayList<>();
    @Override
    public void save(User user) {
        users.add(user);
    }

    @Override
    public List<User> findAll() {
        if (users.isEmpty()) {
            return Collections.emptyList();
        }
            return new ArrayList<>(users);
    }
}
