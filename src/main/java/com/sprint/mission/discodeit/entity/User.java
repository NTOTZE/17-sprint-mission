package com.sprint.mission.discodeit.entity;

import lombok.Getter;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

@Getter
public class User implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /// 도메인 공통 필드
    private final UUID id;
    private final Instant createdAt;
    private Instant updatedAt;

    /// 유저 프로필
    private String name;    //유저이름
    private String imageUrl;

    /// 계정 로그인 정보. 임시배치
    private String email;
    private String password;

    public User(String name, String imageUrl, String email, String password, Instant updatedAt, Instant createdAt) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.imageUrl = imageUrl;
        this.email = email;
        this.password = password;
        this.updatedAt = updatedAt;
        this.createdAt = createdAt;
    }

    public User update(String name, String imageUrl, String email, String password, Instant updatedAt) {
        this.name = name;
        this.imageUrl = imageUrl;
        this.email = email;
        this.password = password;
        this.updatedAt = updatedAt;
        return this;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName()).append('{')
                .append(name)
                .append('(').append(id).append(')').append(',')
                .append(" createdAt=").append(createdAt).append(',')
                .append(" updatedAt=").append(updatedAt).append(',')
                .append(" imageUrl=").append(imageUrl).append(',')
                .append(" email=").append(email).append(',')
                .append(" password=").append(password)
                .append("}");
        return sb.toString();
    }
}
