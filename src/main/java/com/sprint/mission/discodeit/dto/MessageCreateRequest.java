package com.sprint.mission.discodeit.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

@Schema(description = "Message 생성 정보")
public record MessageCreateRequest(

        @NotNull
        @Size(min = 1)
        String content,

        @NotNull
        UUID channelId,

        @NotNull
        UUID authorId
) {
}
