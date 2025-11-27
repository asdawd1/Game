package com.icss.game.service.impl;

import com.icss.game.mapper.GameMapper;
import com.icss.game.model.Game;
import com.icss.game.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameServiceimpl implements GameService{
    //实现类实现接口时必须重写接口中的抽象方法
    @Autowired //自动注入
            GameMapper gm;
    @Override
    public List<Game> findAll(){ return gm.findAll();}

    @Override
    public Game findById(int id) {
        return gm.findById(id);
    }

    @Override
    public List<Game> findIndex(){return gm.findIndex();}

    @Override
    public  List<Game> findPrice99(){return gm.findPrice99();}

    @Override
    public  List<Game> findPrice199(){return gm.findPrice199();}

    @Override
    public  List<Game> findPrice299(){return gm.findPrice299();}

    @Override
    public  List<Game> findPrice399(){return gm.findPrice399();}

    @Override
    public  List<Game> findRating3(){return gm.findRating3();}

    @Override
    public  List<Game> findRating4(){return gm.findRating4();}

    @Override
    public  List<Game> findRating5(){return gm.findRating5();}

    @Override
    public List<Game> findByType(String type) {
        return gm.findByType(type);
    }
    @Override
    public List<Game> searchByName(String keyword) {
        return gm.searchByName(keyword);
    }
    @Override
    public void saveGame(Game game) {
        gm.saveGame(game);
    }
    @Override
    public void deleteGame(int id) {
        gm.deleteGame(id);
    }
    @Override
    public void updateGame(Game game) {
        gm.updateGame(game);
    }
}
