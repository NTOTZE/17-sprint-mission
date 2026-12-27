package com.sprint.mission.discodeit.dto;

import jakarta.validation.constraints.*;
import org.jspecify.annotations.Nullable;

import java.time.Instant;
import java.util.UUID;

public record UserDto(

        @NotNull(message = "id는 null일 수 없습니다.")
        UUID id,

        @NotNull(message = "createdAt은 null일 수 없습니다.")
        @PastOrPresent(message = "createdAt은 현재 또는 과거 시점이어야 합니다.")
        Instant createdAt,

        @NotNull(message = "updatedAt은 null일 수 없습니다.")
        @PastOrPresent(message = "updatedAt은 현재 또는 과거 시점이어야 합니다.")
        Instant updatedAt,

        @NotNull(message = "username은 null일 수 없습니다.")
        @Size(min = 1, message = "username은 1자 이상이어야 합니다.")
        String username,

        @NotNull(message = "email은 null일 수 없습니다.")
        @Email(message = "email은 올바른 이메일 형식이어야 합니다.")
        @Size(min = 1, message = "email은 1자 이상이어야 합니다.")
        String email,

        @Nullable
        UUID profileId,

        boolean online
) {
}
