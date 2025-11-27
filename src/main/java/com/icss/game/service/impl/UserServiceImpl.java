package com.icss.game.service.impl;

import com.icss.game.mapper.UserMapper;
import com.icss.game.model.User;
import com.icss.game.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User login(String username, String password) {
        User user = userMapper.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    @Override
    public void register(User user) {
        userMapper.save(user);
    }

    @Override
    public boolean checkUsernameExists(String username) {
        return userMapper.findByUsername(username) != null;
    }

    @Override
    public boolean checkEmailExists(String email) {
        return userMapper.findByEmail(email) != null;
    }

    @Override
    public User getUserById(Integer id) {
        return userMapper.findById(id);
    }

    @Override
    @Transactional
    public void updatePassword(Integer userId, String oldPassword, String newPassword) {
        try {
            System.out.println("开始修改密码 - 用户ID: " + userId);

            // 验证用户存在性
            User user = userMapper.findById(userId);
            if (user == null) {
                throw new RuntimeException("用户不存在");
            }

            // 验证旧密码
            if (!user.getPassword().equals(oldPassword)) {
                throw new RuntimeException("原密码错误");
            }

            // 验证新密码长度
            if (newPassword == null || newPassword.length() < 6) {
                throw new RuntimeException("新密码长度不能少于6位");
            }

            // 更新密码
            user.setPassword(newPassword);
            userMapper.updatePassword(user);

            System.out.println("密码修改成功 - 用户ID: " + userId);

        } catch (Exception e) {
            System.err.println("修改密码时出错: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("修改密码失败: " + e.getMessage());
        }
    }

    @Override
    @Transactional
    public void updateEmail(Integer userId, String newEmail) {
        try {
            System.out.println("开始修改邮箱 - 用户ID: " + userId + ", 新邮箱: " + newEmail);

            // 验证用户存在性
            User user = userMapper.findById(userId);
            if (user == null) {
                throw new RuntimeException("用户不存在");
            }

            // 验证邮箱格式
            if (newEmail == null || !newEmail.contains("@")) {
                throw new RuntimeException("邮箱格式不正确");
            }

            // 检查邮箱是否已被使用
            User existingUser = userMapper.findByEmail(newEmail);
            if (existingUser != null && !existingUser.getId().equals(userId)) {
                throw new RuntimeException("该邮箱已被其他用户使用");
            }

            // 更新邮箱
            user.setEmail(newEmail);
            userMapper.updateEmail(user);

            System.out.println("邮箱修改成功 - 用户ID: " + userId);

        } catch (Exception e) {
            System.err.println("修改邮箱时出错: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("修改邮箱失败: " + e.getMessage());
        }
    }
}