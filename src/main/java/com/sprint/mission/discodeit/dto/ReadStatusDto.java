package com.sprint.mission.discodeit.dto;

import jakarta.validation.constraints.NotNull;
import org.jspecify.annotations.Nullable;

import java.time.Instant;
import java.util.UUID;

public record ReadStatusDto(

        @NotNull(message = "id는 null일 수 없습니다.")
        UUID id,

        @NotNull(message = "createdAt은 null일 수 없습니다.")
        Instant createdAt,

        @NotNull(message = "updatedAt은 null일 수 없습니다.")
        Instant updatedAt,

        @NotNull(message = "userId는 null일 수 없습니다.")
        UUID userId,

        @NotNull(message = "channelId는 null일 수 없습니다.")
        UUID channelId,

        @Nullable
        Instant lastReadAt
) {
}
