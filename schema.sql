-- Run this once in Navicat / MySQL command line before starting the app
CREATE DATABASE IF NOT EXISTS exp1_db DEFAULT CHARACTER SET utf8mb4;
USE exp1_db;

CREATE TABLE IF NOT EXISTS `user` (
    `id`          BIGINT       NOT NULL AUTO_INCREMENT,
    `username`    VARCHAR(50)  NOT NULL,
    `email`       VARCHAR(100) NOT NULL,
    `age`         INT          NULL,
    `create_time` DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

INSERT INTO `user` (username, email, age) VALUES
    ('alice', 'alice@example.com', 20),
    ('bob', 'bob@example.com', 22);
