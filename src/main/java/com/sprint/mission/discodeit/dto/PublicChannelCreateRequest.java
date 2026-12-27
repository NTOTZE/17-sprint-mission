package com.sprint.mission.discodeit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "Public Channel 생성 정보")
public record PublicChannelCreateRequest(

        @NotNull(message = "name은 null일 수 없습니다.")
        @Size(min = 1, message = "name은 1자 이상이어야 합니다.")
        String name,

        @NotNull(message = "description은 null일 수 없습니다.")
        String description
) {
}
