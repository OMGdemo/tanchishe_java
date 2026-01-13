package com.snakegame.controller;

import com.snakegame.entity.GameRecord;
import com.snakegame.service.GameRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/game")
public class GameRecordController {
    @Autowired
    private GameRecordService gameRecordService;

    @PostMapping("/record")
    public GameRecord saveGameRecord(@RequestBody GameRecordRequest request) {
        return gameRecordService.saveGameRecord(
                request.getPlayer1Score(),
                request.getPlayer2Score(),
                request.getTotalScore(),
                request.getGameTime()
        );
    }

    // 内部类，用于接收请求参数
    static class GameRecordRequest {
        private Integer player1Score;
        private Integer player2Score;
        private Integer totalScore;
        private Integer gameTime;

        // getter and setter methods
        public Integer getPlayer1Score() {
            return player1Score;
        }

        public void setPlayer1Score(Integer player1Score) {
            this.player1Score = player1Score;
        }

        public Integer getPlayer2Score() {
            return player2Score;
        }

        public void setPlayer2Score(Integer player2Score) {
            this.player2Score = player2Score;
        }

        public Integer getTotalScore() {
            return totalScore;
        }

        public void setTotalScore(Integer totalScore) {
            this.totalScore = totalScore;
        }

        public Integer getGameTime() {
            return gameTime;
        }

        public void setGameTime(Integer gameTime) {
            this.gameTime = gameTime;
        }
    }
}