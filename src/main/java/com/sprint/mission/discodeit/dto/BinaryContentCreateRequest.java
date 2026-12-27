package com.sprint.mission.discodeit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "Binary Content 생성 정보")
public record BinaryContentCreateRequest(

        @NotNull
        @Size(min = 1)
        String fileName,

        @NotBlank
        String contentType,

        @NotEmpty
        byte[] bytes
) {
}
