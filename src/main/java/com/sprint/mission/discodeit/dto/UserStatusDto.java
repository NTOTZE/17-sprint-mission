package com.sprint.mission.discodeit.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.time.Instant;
import java.util.UUID;

public record UserStatusDto(

        @NotNull(message = "id는 null일 수 없습니다.")
        UUID id,

        @NotNull(message = "createdAt은 null일 수 없습니다.")
        @PastOrPresent(message = "createdAt은 현재 또는 과거 시점이어야 합니다.")
        Instant createdAt,

        @NotNull(message = "updatedAt은 null일 수 없습니다.")
        @PastOrPresent(message = "updatedAt은 현재 또는 과거 시점이어야 합니다.")
        Instant updatedAt,

        @NotNull(message = "userId는 null일 수 없습니다.")
        UUID userId,

        @NotNull(message = "lastActiveAt은 null일 수 없습니다.")
        @PastOrPresent(message = "lastActiveAt은 현재 또는 과거 시점이어야 합니다.")
        Instant lastActiveAt
) {
}
