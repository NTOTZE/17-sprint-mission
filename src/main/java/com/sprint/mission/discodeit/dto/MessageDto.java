package com.sprint.mission.discodeit.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record MessageDto(

        @NotNull(message = "id는 null일 수 없습니다.")
        UUID id,

        @NotNull(message = "createdAt은 null일 수 없습니다.")
        @PastOrPresent(message = "createdAt은 현재 또는 과거 시점이어야 합니다.")
        Instant createdAt,

        @NotNull(message = "updatedAt은 null일 수 없습니다.")
        @PastOrPresent(message = "updatedAt은 현재 또는 과거 시점이어야 합니다.")
        Instant updatedAt,

        @NotNull(message = "content은 null일 수 없습니다.")
        @Size(min = 1, message = "content은 1자 이상이어야 합니다.")
        String content,

        @NotNull(message = "authorId는 null일 수 없습니다.")
        UUID authorId,

        @NotNull(message = "channelId는 null일 수 없습니다.")
        UUID channelId,

        @NotNull(message = "attachmentIds는 null일 수 없습니다.")
        List<@NotNull(message = "attachmentIds의 각 요소는 null일 수 없습니다.") UUID>
        attachmentIds
) {
}
