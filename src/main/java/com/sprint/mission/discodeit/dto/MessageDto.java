package com.sprint.mission.discodeit.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record MessageDto(

        @NotNull
        UUID id,

        @NotNull
        @PastOrPresent
        Instant createdAt,

        @NotNull
        @PastOrPresent
        Instant updatedAt,

        @NotNull
        @Size(min = 1)
        String content,

        @NotNull
        UUID authorId,

        @NotNull
        UUID channelId,

        @NotNull
        List<@NotNull UUID>
        attachmentIds
) {
}
