-- 创建音乐数据库
CREATE DATABASE IF NOT EXISTS sens_music DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE sens_music;

-- 创建曲风表
CREATE TABLE IF NOT EXISTS music_style (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    name VARCHAR(50) NOT NULL COMMENT '曲风名称',
    description VARCHAR(200) COMMENT '曲风描述',
    is_enabled TINYINT(1) NOT NULL DEFAULT 1 COMMENT '是否启用：0-禁用，1-启用',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='曲风表';

-- 创建歌曲表
CREATE TABLE IF NOT EXISTS music_song (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    title VARCHAR(100) NOT NULL COMMENT '歌曲标题',
    artist VARCHAR(100) NOT NULL COMMENT '艺术家',
    album VARCHAR(100) COMMENT '专辑',
    duration INT COMMENT '歌曲时长（秒）',
    file_path VARCHAR(200) NOT NULL COMMENT '歌曲文件路径',
    cover_url VARCHAR(200) COMMENT '封面图片URL',
    style_id BIGINT COMMENT '曲风ID',
    is_enabled TINYINT(1) NOT NULL DEFAULT 1 COMMENT '是否启用：0-禁用，1-启用',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    FOREIGN KEY (style_id) REFERENCES music_style(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='歌曲表';

-- 创建歌单表
CREATE TABLE IF NOT EXISTS music_playlist (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    name VARCHAR(100) NOT NULL COMMENT '歌单名称',
    description VARCHAR(200) COMMENT '歌单描述',
    cover_url VARCHAR(200) COMMENT '歌单封面链接',
    creator_id BIGINT NOT NULL COMMENT '创建者ID',
    type INT NOT NULL DEFAULT 0 COMMENT '歌单类型：0-自定义，1-系统推荐，2-AI生成',
    status INT NOT NULL DEFAULT 1 COMMENT '状态：0-禁用，1-启用，2-私有',
    play_count INT NOT NULL DEFAULT 0 COMMENT '播放次数',
    collect_count INT NOT NULL DEFAULT 0 COMMENT '收藏次数',
    song_count INT NOT NULL DEFAULT 0 COMMENT '歌曲数量',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='歌单表';

-- 创建歌单歌曲关联表
CREATE TABLE IF NOT EXISTS music_playlist_song (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    playlist_id BIGINT NOT NULL COMMENT '歌单ID',
    song_id BIGINT NOT NULL COMMENT '歌曲ID',
    sort_order INT NOT NULL DEFAULT 0 COMMENT '排序顺序',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    FOREIGN KEY (playlist_id) REFERENCES music_playlist(id),
    FOREIGN KEY (song_id) REFERENCES music_song(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='歌单歌曲关联表';

-- 创建听歌记录表
CREATE TABLE IF NOT EXISTS music_play_record (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    song_id BIGINT NOT NULL COMMENT '歌曲ID',
    play_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '播放时间',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    FOREIGN KEY (song_id) REFERENCES music_song(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='听歌记录表';

-- 插入初始数据
INSERT INTO music_style (name, description) VALUES 
('流行音乐', '流行音乐是指广泛流传于大众之间的音乐形式，通常具有简单易懂的旋律和歌词。'),
('摇滚音乐', '摇滚音乐是一种起源于20世纪50年代的音乐形式，通常具有强烈的节奏和电吉他演奏。'),
('古典音乐', '古典音乐是指从巴洛克时期到浪漫主义时期的音乐形式，通常具有复杂的结构和丰富的情感表达。'),
('爵士乐', '爵士乐是一种起源于20世纪初的音乐形式，通常具有即兴演奏和复杂的和声结构。'),
('电子音乐', '电子音乐是一种使用电子乐器和技术制作的音乐形式，通常具有强烈的节奏和合成音效。');
