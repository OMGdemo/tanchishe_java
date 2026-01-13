-- 创建数据库
CREATE DATABASE IF NOT EXISTS snake_game;

-- 使用数据库
\c snake_game;

-- 创建游戏记录表
CREATE TABLE IF NOT EXISTS game_record (
    id SERIAL PRIMARY KEY COMMENT '记录ID',
    player1_score INT NOT NULL COMMENT '玩家1分数',
    player2_score INT NOT NULL COMMENT '玩家2分数',
    total_score INT NOT NULL COMMENT '总分数',
    game_time INT NOT NULL COMMENT '游戏时长（秒）',
    create_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT='游戏记录表';