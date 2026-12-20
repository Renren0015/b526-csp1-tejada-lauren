package com.joysistvi.s21.activity.service;

import com.joysistvi.s21.activity.model.User;

import java.util.List;

public interface UserService {
    List<User> getAllActiveUsers();
    List<User> getAllArchivedUsers();
    boolean createUser(String username, String rawPassword, String email);
    boolean updateUser(int id, String username, String email);
    boolean deleteUser(int id);
    boolean archiveUser(int id);
    boolean restoreUser(int id);
    List<User> searchUsers(String keyword);
    User loginUser(String username, String rawPassword);
    User findById(int id);
}