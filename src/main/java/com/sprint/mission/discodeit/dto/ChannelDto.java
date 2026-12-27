package com.sprint.mission.discodeit.dto;

import com.sprint.mission.discodeit.entity.ChannelType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import org.jspecify.annotations.Nullable;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record ChannelDto(

        @NotNull(message = "id는 null일 수 없습니다.")
        UUID id,

        @NotNull(message = "type은 null일 수 없습니다.")
        ChannelType type,

        @Nullable
        @Size(min = 1, message = "name은 1자 이상이어야 합니다.")
        String name,

        @Nullable
        String description,

        @Nullable
        List<@NotNull(message = "participantIds의 각 요소는 null일 수 없습니다.") UUID> participantIds,

        @Nullable
        @PastOrPresent(message = "lastMessageAt은 현재 또는 과거 시점이어야 합니다.")
        Instant lastMessageAt
) {
}
