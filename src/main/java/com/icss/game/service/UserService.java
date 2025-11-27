package com.icss.game.service;

import com.icss.game.model.User;

public interface UserService {
    User login(String username, String password);
    void register(User user);
    boolean checkUsernameExists(String username);
    boolean checkEmailExists(String email);
    User getUserById(Integer id);
    void updatePassword(Integer userId, String oldPassword, String newPassword); // 新增修改密码方法
    void updateEmail(Integer userId, String newEmail); // 新增修改邮箱方法
}