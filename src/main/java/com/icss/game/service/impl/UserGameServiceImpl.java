package com.icss.game.service.impl;

import com.icss.game.mapper.UserGameMapper;
import com.icss.game.model.UserGame;
import com.icss.game.service.UserGameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserGameServiceImpl implements UserGameService {

    @Autowired
    private UserGameMapper userGameMapper;

    @Override
    public void purchaseGame(Integer userId, Integer gameId) {
        try {
            System.out.println("执行购买操作 - 用户ID: " + userId + ", 游戏ID: " + gameId);
            // 检查是否已经购买过
            if (!hasPurchasedGame(userId, gameId)) {
                UserGame userGame = new UserGame();
                userGame.setUserId(userId);
                userGame.setGameId(gameId);
                userGameMapper.save(userGame);
                System.out.println("购买记录保存成功");
            } else {
                System.out.println("用户已购买过此游戏");
            }
        } catch (Exception e) {
            System.err.println("保存购买记录时出错: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("购买失败: " + e.getMessage());
        }
    }

    @Override
    public List<UserGame> getUserGames(Integer userId) {
        try {
            System.out.println("获取用户游戏列表 - 用户ID: " + userId);
            return userGameMapper.findByUserId(userId);
        } catch (Exception e) {
            System.err.println("获取用户游戏列表时出错: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("获取游戏列表失败: " + e.getMessage());
        }
    }

    @Override
    public boolean hasPurchasedGame(Integer userId, Integer gameId) {
        try {
            System.out.println("检查购买状态 - 用户ID: " + userId + ", 游戏ID: " + gameId);
            int count = userGameMapper.existsByUserIdAndGameId(userId, gameId);
            boolean hasPurchased = count > 0;
            System.out.println("购买状态检查结果: " + hasPurchased);
            return hasPurchased;
        } catch (Exception e) {
            System.err.println("检查购买状态时出错: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public void deleteUserGame(Integer userGameId, Integer userId) {
        try {
            System.out.println("删除用户游戏记录 - 记录ID: " + userGameId + ", 用户ID: " + userId);

            // 先验证该记录属于当前用户
            UserGame userGame = userGameMapper.findById(userGameId);
            if (userGame == null) {
                throw new RuntimeException("游戏记录不存在");
            }

            if (!userGame.getUserId().equals(userId)) {
                throw new RuntimeException("无权删除此游戏记录");
            }

            // 执行删除
            userGameMapper.deleteById(userGameId);
            System.out.println("用户游戏记录删除成功");

        } catch (Exception e) {
            System.err.println("删除用户游戏记录时出错: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("删除失败: " + e.getMessage());
        }
    }

    @Override
    public UserGame getUserGameById(Integer userGameId) {
        try {
            return userGameMapper.findById(userGameId);
        } catch (Exception e) {
            System.err.println("根据ID查询用户游戏记录时出错: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("查询游戏记录失败: " + e.getMessage());
        }
    }
}