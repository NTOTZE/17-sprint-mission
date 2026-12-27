package com.sprint.mission.discodeit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import org.jspecify.annotations.Nullable;

@Schema(description = "수정할 User 정보")
public record UserUpdateRequest(

        @Nullable
        @Size(min = 1, message = "newUsername은 1자 이상이어야 합니다.")
        String newUsername,

        @Nullable
        @Email(message = "newEmail은 올바른 이메일 형식이어야 합니다.")
        @Size(min = 1, message = "newEmail은 1자 이상이어야 합니다.")
        String newEmail,

        @Nullable
        @Size(min = 1, message = "newPassword는 1자 이상이어야 합니다.")
        String newPassword
) {
}
