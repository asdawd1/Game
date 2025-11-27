package com.icss.game.mapper;


import org.apache.ibatis.annotations.*;
import com.icss.game.model.Game;

import java.util.List;

@Mapper
public interface GameMapper {
    //通过注解写sql
    //增insert；删delete；改upate；查select；
    //实体类字段名字和数据库字段名字不一致时，通过as或者空格给字段起别名
    //别名需要和实体类字段名一致
    @Select("select id as id,name,author,type,content,img,rating,price,background from games")
     List<Game> findAll();

    //当查询条件只有一个时#{名字随便起}，通常情况只有一个条件时#{value}
    @Select("select id as id,name,author,type,content,img,rating,price,background from games where id = #{value}")
    Game findById(int id);


    //在游戏首页显示前四条数据
    //limit 5    //查询前五条数据
    //limit n,m  //从第n条开始，查询m条数据
    @Select("select id as id,name,author,type,content,img,rating,price,background from games limit 4")
    List<Game> findIndex();


    //查询价格0-99的游戏
    @Select("SELECT id AS id, name, author, type, content, img, rating, price,background FROM games WHERE price BETWEEN 0 AND 99")
     List<Game> findPrice99();

    //查询价格100-199的游戏
    @Select("SELECT id AS id, name, author, type, content, img, rating, price,background FROM games WHERE price BETWEEN 100 AND 199")
    public List<Game> findPrice199();

    //查询价格200-299的游戏
    @Select("SELECT id AS id, name, author, type, content, img, rating, price,background FROM games WHERE price BETWEEN 200 AND 299")
    public  List<Game> findPrice299();


    //查询价格300-399的游戏
    @Select("SELECT id AS id, name, author, type, content, img, rating, price,background FROM games WHERE price BETWEEN 300 AND 399")
    public  List<Game> findPrice399();

    //查询评分在0-3之间的游戏
    @Select("SELECT id AS id, name, author, type, content, img, rating, price,background FROM games WHERE rating BETWEEN 0 AND 3")
    List<Game> findRating3();

    //查询评分在3-4之间的游戏
    @Select("SELECT id AS id, name, author, type, content, img, rating, price,background FROM games WHERE rating BETWEEN 3 AND 4")
    List<Game> findRating4();

    //查询评分在4-5之间的游戏
    @Select("SELECT id AS id, name, author, type, content, img, rating, price,background FROM games WHERE rating BETWEEN 4 AND 5")
    List<Game> findRating5();

    //按类型查询游戏
    @Select("SELECT id AS id, name, author, type, content, img, rating, price,background FROM games WHERE type = #{type}")
    List<Game> findByType(String type);

    //搜索
    @Select("SELECT id AS id, name, author, type, content, img, rating, price,background FROM games WHERE name LIKE CONCAT('%', #{keyword}, '%')")
    List<Game> searchByName(String keyword);

    //添加游戏
    @Insert("INSERT INTO games(name, author, type, content, img, rating, price, background) " +
            "VALUES(#{name}, #{author}, #{type}, #{content}, #{img}, #{rating}, #{price}, #{background})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void saveGame(Game game);

    // 删除游戏
    @Delete("DELETE FROM games WHERE id = #{id}")
    void deleteGame(int id);

    // 更新游戏
    @Update("UPDATE games SET name=#{name}, author=#{author}, type=#{type}, content=#{content}, " +
            "img=#{img}, rating=#{rating}, price=#{price}, background=#{background} WHERE id=#{id}")
    void updateGame(Game game);

}