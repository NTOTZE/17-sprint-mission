package com.sprint.mission.discodeit.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import org.jspecify.annotations.Nullable;

@Schema(description = "수정할 User 정보")
public record UserUpdateRequest(

        @Nullable
        @Size(min = 1)
        String newUsername,

        @Nullable
        @Email
        @Size(min = 1)
        String newEmail,

        @Nullable
        @Size(min = 1)
        String newPassword
) {
}
