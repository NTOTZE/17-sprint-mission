package com.sprint.mission.discodeit.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.Instant;
import java.util.UUID;

public record BinaryContentDto(

        @NotNull(message = "id는 null일 수 없습니다.")
        UUID id,

        @NotNull(message = "createdAt은 null일 수 없습니다.")
        Instant createdAt,

        @NotNull(message = "filename은 null일 수 없습니다.")
        @Size(min = 1, message = "filename은 1자 이상이어야 합니다.")
        String fileName,

        @NotBlank(message = "contentType은 null/empty/blank 일 수 없습니다.")
        String contentType,

        @NotEmpty(message = "bytes는 null/empty 일 수 없습니다.")
        byte[] bytes
) {
}
