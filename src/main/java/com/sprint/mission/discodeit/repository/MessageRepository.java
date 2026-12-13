package com.sprint.mission.discodeit.repository;

import com.sprint.mission.discodeit.entity.Message;

import java.util.List;
import java.util.UUID;

public interface MessageRepository {
    String DIRECTORY_NAME = "messages";
    String PRE_FIX = "message_";
    String POST_FIX = ".ser";

    Message save(Message entity);
    Message findById(UUID id);
    List<Message> findAllById(List<UUID> ids);
    List<Message> findAll();
    boolean delete(UUID id);

    List<Message> findAllByChannelId(UUID channelId);
}
