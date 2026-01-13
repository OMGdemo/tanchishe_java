package com.snakegame.service;

import com.snakegame.entity.GameRecord;
import com.snakegame.repository.GameRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GameRecordService {
    @Autowired
    private GameRecordRepository gameRecordRepository;

    public GameRecord saveGameRecord(Integer player1Score, Integer player2Score, Integer totalScore, Integer gameTime) {
        GameRecord gameRecord = new GameRecord();
        gameRecord.setPlayer1Score(player1Score);
        gameRecord.setPlayer2Score(player2Score);
        gameRecord.setTotalScore(totalScore);
        gameRecord.setGameTime(gameTime);
        return gameRecordRepository.save(gameRecord);
    }
}