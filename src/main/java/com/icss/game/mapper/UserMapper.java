package com.icss.game.mapper;

import com.icss.game.model.User;
import org.apache.ibatis.annotations.*;

@Mapper
public interface UserMapper {
    @Insert("INSERT INTO users(username, password, email, register_date) " +
            "VALUES(#{username}, #{password}, #{email}, #{registerDate})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void save(User user);

    @Select("SELECT * FROM users WHERE username = #{username}")
    User findByUsername(String username);

    @Select("SELECT * FROM users WHERE email = #{email}")
    User findByEmail(String email);

    @Select("SELECT * FROM users WHERE id = #{id}")
    User findById(Integer id);

    // 新增：更新密码
    @Update("UPDATE users SET password = #{password} WHERE id = #{id}")
    void updatePassword(User user);

    // 新增：更新邮箱
    @Update("UPDATE users SET email = #{email} WHERE id = #{id}")
    void updateEmail(User user);
}