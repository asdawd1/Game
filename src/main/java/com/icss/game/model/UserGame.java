package com.icss.game.model;

import lombok.Data;
import java.util.Date;

@Data
public class UserGame {
    private Integer id;
    private Integer userId;
    private Integer gameId;
    private Date purchaseDate;
    private Game game;
}