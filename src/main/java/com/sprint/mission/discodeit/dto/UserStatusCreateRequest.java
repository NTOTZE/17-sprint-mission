package com.sprint.mission.discodeit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.time.Instant;
import java.util.UUID;

@Schema(description = "User 온라인 상태 생성 정보")
public record UserStatusCreateRequest(

        @NotNull(message = "userId는 null일 수 없습니다.")
        UUID userId,

        @NotNull(message = "lastActiveAt은 null일 수 없습니다.")
        @PastOrPresent(message = "lastActiveAt은 현재 또는 과거 시점이어야 합니다.")
        Instant lastActiveAt
) {
}
