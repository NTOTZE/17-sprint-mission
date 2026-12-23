package com.sprint.mission.discodeit.dto;

import jakarta.validation.constraints.*;
import org.jspecify.annotations.Nullable;

import java.time.Instant;
import java.util.UUID;

public record UserDto(

        @NotNull
        UUID id,

        @NotNull
        @PastOrPresent
        Instant createdAt,

        @NotNull
        @PastOrPresent
        Instant updatedAt,

        @NotNull
        @Size(min = 1)
        String username,

        @NotNull
        @Email
        @Size(min = 1)
        String email,

        @Nullable
        UUID profileId,

        boolean online
) {
}
