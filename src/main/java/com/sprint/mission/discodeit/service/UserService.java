package com.sprint.mission.discodeit.service;

import com.sprint.mission.discodeit.dto.BinaryContentCreateRequest;
import com.sprint.mission.discodeit.dto.UserCreateRequest;
import com.sprint.mission.discodeit.dto.UserDto;
import com.sprint.mission.discodeit.entity.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserService {
    /// Create
    UserDto create(UserCreateRequest request, Optional<BinaryContentCreateRequest> profile);

    /// Read
    UserDto findById(UUID id);

    List<UserDto> findAllById(List<UUID> ids);

    List<UserDto> findAll();

    /// Update
    UserDto update(UUID id, UserCreateRequest request, Optional<BinaryContentCreateRequest> profile);

    /// Delete
    void delete(UUID id);
}
