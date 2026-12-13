package com.sprint.mission.discodeit.repository;

import com.sprint.mission.discodeit.entity.Channel;

import java.util.List;
import java.util.UUID;

public interface ChannelRepository {
    String DIRECTORY_NAME = "channels";
    String PRE_FIX = "channel_";
    String POST_FIX = ".ser";

    Channel save(Channel entity);

    Channel findById(UUID id);

    List<Channel> findAllById(List<UUID> ids);

    List<Channel> findAll();

    boolean delete(UUID id);
}
