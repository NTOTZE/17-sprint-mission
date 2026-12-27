package com.sprint.mission.discodeit.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

@Schema(description = "Message 생성 정보")
public record MessageCreateRequest(

        @NotNull(message = "content은 null일 수 없습니다.")
        @Size(min = 1, message = "content은 1자 이상이어야 합니다.")
        String content,

        @NotNull(message = "channelId는 null일 수 없습니다.")
        UUID channelId,

        @NotNull(message = "authorId는 null일 수 없습니다.")
        UUID authorId
) {
}
