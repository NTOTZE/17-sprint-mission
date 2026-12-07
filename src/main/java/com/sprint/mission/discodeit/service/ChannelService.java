package com.sprint.mission.discodeit.service;

import com.sprint.mission.discodeit.entity.Channel;
import com.sprint.mission.discodeit.entity.ChannelType;

import java.util.List;
import java.util.UUID;

public interface ChannelService {
    /// Create
    Channel create(ChannelType type, String name, String description);

    /// Read
    Channel findById(UUID id);

    List<Channel> findAllById(List<UUID> ids);

    List<Channel> findAll();

    /// Update
    Channel update(UUID id, ChannelType type, String name, String description);

    /// Delete
    void delete(UUID id);
}
