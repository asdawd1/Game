package com.icss.game.mapper;

import com.icss.game.model.UserGame;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserGameMapper {

    @Insert("INSERT INTO user_games(user_id, game_id) VALUES(#{userId}, #{gameId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void save(UserGame userGame);

    @Select("SELECT ug.*, g.id as game_id, g.name, g.author, g.type, g.content, g.img, g.background, g.rating, g.price " +
            "FROM user_games ug " +
            "JOIN games g ON ug.game_id = g.id " +
            "WHERE ug.user_id = #{userId} " +
            "ORDER BY ug.purchase_date DESC")
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "userId", column = "user_id"),
            @Result(property = "gameId", column = "game_id"),
            @Result(property = "purchaseDate", column = "purchase_date"),
            @Result(property = "game.id", column = "game_id"),
            @Result(property = "game.name", column = "name"),
            @Result(property = "game.author", column = "author"),
            @Result(property = "game.type", column = "type"),
            @Result(property = "game.content", column = "content"),
            @Result(property = "game.img", column = "img"),
            @Result(property = "game.background", column = "background"),
            @Result(property = "game.rating", column = "rating"),
            @Result(property = "game.price", column = "price")
    })
    List<UserGame> findByUserId(Integer userId);

    // 修复：使用@Param注解明确指定参数名
    @Select("SELECT COUNT(*) FROM user_games WHERE user_id = #{userId} AND game_id = #{gameId}")
    int existsByUserIdAndGameId(@Param("userId") Integer userId, @Param("gameId") Integer gameId);

    // 新增：根据ID查询用户游戏记录
    @Select("SELECT ug.*, g.id as game_id, g.name, g.author, g.type, g.content, g.img, g.background, g.rating, g.price " +
            "FROM user_games ug " +
            "JOIN games g ON ug.game_id = g.id " +
            "WHERE ug.id = #{id}")
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "userId", column = "user_id"),
            @Result(property = "gameId", column = "game_id"),
            @Result(property = "purchaseDate", column = "purchase_date"),
            @Result(property = "game.id", column = "game_id"),
            @Result(property = "game.name", column = "name"),
            @Result(property = "game.author", column = "author"),
            @Result(property = "game.type", column = "type"),
            @Result(property = "game.content", column = "content"),
            @Result(property = "game.img", column = "img"),
            @Result(property = "game.background", column = "background"),
            @Result(property = "game.rating", column = "rating"),
            @Result(property = "game.price", column = "price")
    })
    UserGame findById(Integer id);

    // 新增：根据ID删除用户游戏记录
    @Delete("DELETE FROM user_games WHERE id = #{id}")
    void deleteById(Integer id);
}