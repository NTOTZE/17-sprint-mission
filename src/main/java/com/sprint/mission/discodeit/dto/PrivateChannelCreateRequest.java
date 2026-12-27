package com.sprint.mission.discodeit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

@Schema(description = "Private Channel 생성 정보")
public record PrivateChannelCreateRequest(

        @NotEmpty(message = "participantIds는 null/empty 일 수 없습니다.")
        List<@NotNull(message = "participantIds의 각 요소는 null일 수 없습니다.") UUID> participantIds
) {
}
