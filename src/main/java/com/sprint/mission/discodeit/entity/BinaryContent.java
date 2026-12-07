package com.sprint.mission.discodeit.entity;

import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Getter
public class BinaryContent {

    /// 도메인 공통 필드
    private final UUID id;
    private final Instant createdAt;

    public BinaryContent(Instant createdAt) {
        this.id = UUID.randomUUID();
        this.createdAt = createdAt;
    }
}
