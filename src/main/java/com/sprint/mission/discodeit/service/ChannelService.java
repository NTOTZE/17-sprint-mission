package com.sprint.mission.discodeit.service;

import com.sprint.mission.discodeit.dto.ChannelDto;
import com.sprint.mission.discodeit.dto.PrivateChannelCreateRequest;
import com.sprint.mission.discodeit.dto.PublicChannelCreateRequest;
import com.sprint.mission.discodeit.dto.PublicChannelUpdateRequest;

import java.util.List;
import java.util.UUID;

public interface ChannelService {
    /// Create
    ChannelDto createPublic(PublicChannelCreateRequest request);
    ChannelDto createPrivate(PrivateChannelCreateRequest request);

    /// Read
    ChannelDto findById(UUID id);

    List<ChannelDto> findAllByUserId(UUID userId);

    /// Update
    ChannelDto update(UUID id, PublicChannelUpdateRequest request);

    /// Delete
    void delete(UUID id);
}
