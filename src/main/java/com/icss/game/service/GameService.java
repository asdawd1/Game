package com.icss.game.service;

import com.icss.game.model.Game;

import java.util.List;

public interface GameService {
    //业务接口

    //抽象关键字：abstract
    //接口下不能创建普通方法
    //抽象方法：没有方法体的方法为抽象方法
    //接口中创建抽象方法可以省略抽象关键字abstract
    //查询酒店所有信息
    //普通/静态方法
    //修饰符  (static)  返回值  方法名(参数){方法体}
    //全查询
     List<Game> findAll();
    //根据id进行查询
     Game findById(int id);
    //查询前四个数据
     List<Game> findIndex();
    //查询价格0-99的游戏
    List<Game> findPrice99();
    //查询价格100-199的游戏
    List<Game> findPrice199();

    //查询价格100-199的游戏
    List<Game> findPrice299();

    //查询价格100-199的游戏
    List<Game> findPrice399();

    //查询评分在0-3的游戏
    List <Game> findRating3();

    //查询评分在3-4的游戏
    List <Game> findRating4();

    //查询评分在3-4的游戏
    List <Game> findRating5();

    //按类型查询游戏
    List<Game> findByType(String type);

    //搜索
    List<Game> searchByName(String keyword);

    // 添加游戏
    void saveGame(Game game);

    // 删除游戏
    void deleteGame(int id);

    // 更新游戏
    void updateGame(Game game);
}
