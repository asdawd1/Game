    package com.icss.game.service;

    import com.icss.game.model.UserGame;
    import java.util.List;

    public interface UserGameService {
        void purchaseGame(Integer userId, Integer gameId);
        List<UserGame> getUserGames(Integer userId);
        boolean hasPurchasedGame(Integer userId, Integer gameId);
        void deleteUserGame(Integer userGameId, Integer userId); // 新增删除方法
        UserGame getUserGameById(Integer userGameId); // 新增根据ID查询方法
    }