
-- 유저 (고객 + CS담당자 통합)
CREATE TABLE users (
                       user_id       BIGINT AUTO_INCREMENT PRIMARY KEY,
                       login_id      VARCHAR(50)  NOT NULL UNIQUE COMMENT '로그인 아이디',
                       user_name     VARCHAR(50)  NOT NULL COMMENT '이름',
                       user_password VARCHAR(200) NOT NULL COMMENT '비밀번호',
                       user_auth     ENUM('ROLE_USER','ROLE_ADMIN') NOT NULL COMMENT '권한'
);

-- 문의 내용
CREATE TABLE cs (
                    cs_id       BIGINT AUTO_INCREMENT PRIMARY KEY,
                    user_id     BIGINT       NOT NULL COMMENT '문의한 고객 FK',
                    cs_title    VARCHAR(200) NOT NULL COMMENT '제목',
                    cs_category ENUM('DISCONTENT','PROPOSAL','EXCHANGE','PRAISE','ETC') NOT NULL COMMENT '분류',
                    cs_text     LONGTEXT     NOT NULL COMMENT '본문',
                    is_answered BOOLEAN      NOT NULL DEFAULT FALSE COMMENT '답변 여부',
                    created_at  DATETIME     NOT NULL COMMENT '작성일시',
                    FOREIGN KEY (user_id) REFERENCES users(user_id)
);

-- 답변
CREATE TABLE cs_answer (
                           answer_id   BIGINT AUTO_INCREMENT PRIMARY KEY,
                           user_id     BIGINT   NOT NULL COMMENT '답변한 CS담당자 FK',
                           cs_id       BIGINT   NOT NULL UNIQUE COMMENT '문의 FK (1:1)',
                           answer_text LONGTEXT NOT NULL COMMENT '답변 내용',
                           answered_at DATETIME NOT NULL COMMENT '답변 일시',
                           FOREIGN KEY (user_id) REFERENCES users(user_id),
                           FOREIGN KEY (cs_id)   REFERENCES cs(cs_id)
);

-- cs이미지
CREATE TABLE cs_image (
                          cs_image_id   BIGINT AUTO_INCREMENT PRIMARY KEY,
                          cs_id         BIGINT       NOT NULL COMMENT '문의 FK',
                          cs_image      LONGTEXT     NOT NULL COMMENT 'base64 인코딩 이미지',
                          cs_image_type VARCHAR(100) NOT NULL COMMENT 'MIME type (image/jpeg 등)',
                          FOREIGN KEY (cs_id) REFERENCES cs(cs_id)
);

-- 테스트용 초기 데이터
INSERT INTO users (login_id, user_name, user_password, user_auth) VALUES
                ('customer1', '홍길동', 'pass1234', 'ROLE_USER'),
                ('customer2', '김철수', 'pass1234', 'ROLE_USER'),
                ('admin1',    '관리자', 'admin1234', 'ROLE_ADMIN');
