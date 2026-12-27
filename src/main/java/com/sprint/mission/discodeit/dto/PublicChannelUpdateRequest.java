package com.sprint.mission.discodeit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import org.jspecify.annotations.Nullable;

@Schema(description = "수정할 Channel 정보")
public record PublicChannelUpdateRequest(

        @Nullable
        @Size(min = 1, message = "newName은 1자 이상이어야 합니다.")
        String newName,

        @Nullable
        String newDescription
) {
}
