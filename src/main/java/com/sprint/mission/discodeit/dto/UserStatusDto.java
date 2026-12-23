package com.sprint.mission.discodeit.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.time.Instant;
import java.util.UUID;

public record UserStatusDto(

        @NotNull
        UUID id,

        @NotNull
        @PastOrPresent
        Instant createdAt,

        @NotNull
        @PastOrPresent
        Instant updatedAt,

        @NotNull
        UUID userId,

        @NotNull
        @PastOrPresent
        Instant lastActiveAt
) {
}
