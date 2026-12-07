package com.sprint.mission.discodeit.entity;

import lombok.Getter;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

@Getter
public class Message  implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /// 도메인 공통 필드
    private final UUID id;
    private final Instant createdAt;
    private Instant updatedAt;

    /// 메세지 본문, 마크다운
    private String content;
    /// 작성한 유저의 UUID
    private UUID authorId;
    /// 작성된 채널의 UUID
    private UUID channelId;

    public Message(String content, UUID authorId, UUID channelId, Instant updatedAt, Instant createdAt) {
        this.id = UUID.randomUUID();
        this.content = content;
        this.authorId = authorId;
        this.channelId = channelId;
        this.updatedAt = updatedAt;
        this.createdAt = createdAt;
    }

    public Message update(String content, UUID authorId, UUID channelId, Instant updatedAt) {
        this.content = content;
        this.authorId = authorId;
        this.channelId = channelId;
        this.updatedAt = updatedAt;
        return this;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName()).append('{')
                .append('(').append(id).append(')').append(',')
                .append(" createdAt=").append(createdAt).append(',')
                .append(" updatedAt=").append(updatedAt).append(',')
                .append(" content=").append(content).append(',')
                .append(" authorId=").append(authorId).append(')').append(',')
                .append(" channelId=").append(channelId).append(')')
                .append("}");
        return sb.toString();
    }
}
