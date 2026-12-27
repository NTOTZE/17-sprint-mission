package com.sprint.mission.discodeit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.time.Instant;

@Schema(description = "수정할 읽음 상태 정보")
public record ReadStatusUpdateRequest(

        @NotNull(message = "newLastReadAt은 null일 수 없습니다.")
        @PastOrPresent(message = "newLastReadAt은 현재 또는 과거 시점이어야 합니다.")
        Instant newLastReadAt
) {
}
