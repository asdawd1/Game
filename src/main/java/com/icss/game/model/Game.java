package com.icss.game.model;

import lombok.Data;

@Data
public class Game {
    //实体类
    //封装game属性
    //游戏编号
    private int id;
    //游戏名字
    private String name;
    //游戏开发者
    private String author;
    //游戏类型
    private String type;
    //游戏简介
    private String content;
    //游戏图标
    private String img;
    //游戏背景
    private String background;
    //游戏评分
    private double rating;
    //游戏售价
    private double price;
}
