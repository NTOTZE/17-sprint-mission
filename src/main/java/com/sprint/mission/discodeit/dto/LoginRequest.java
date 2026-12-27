package com.sprint.mission.discodeit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "로그인 정보")
public record LoginRequest(

        @NotNull(message = "username은 null일 수 없습니다.")
        @Size(min = 1, message = "username은 1자 이상이어야 합니다.")
        String username,

        @NotNull(message = "password는 null일 수 없습니다.")
        @Size(min = 1, message = "password는 1자 이상이어야 합니다.")
        String password
) {
}
