package service;

import models.Users;

import java.util.List;

public interface UserService {
    void deleteUser(List<Users> users, int id);
}
