package com.sprint.mission.discodeit.entity;

import lombok.Getter;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

@Getter
public class Channel implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    
    /// 도메인 공통 필드
    private final UUID id;
    private final Instant createdAt;
    private Instant updatedAt;

    /// 채널 이름
    private String name;

    /// 채널이 속한 서버 Id
    private UUID serverId;

    public Channel(String name, UUID serverId, Instant updatedAt, Instant createdAt) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.serverId = serverId;
        this.updatedAt = updatedAt;
        this.createdAt = createdAt;
    }

    public Channel update(String name, UUID serverId, Instant updatedAt) {
        this.name = name;
        this.serverId = serverId;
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
                .append(" serverId=").append(serverId).append(')')
                .append("}");
        return sb.toString();
    }
}
