package com.sprint.mission.discodeit.dto;

import jakarta.validation.constraints.*;

import java.time.Instant;
import java.util.UUID;

public record BinaryContentDto(

        @NotNull
        UUID id,

        @NotNull
        @PastOrPresent
        Instant createdAt,

        @NotNull
        @Size(min = 1)
        String fileName,

        @NotBlank
        String contentType,

        @NotEmpty
        byte[] bytes
) {
}
