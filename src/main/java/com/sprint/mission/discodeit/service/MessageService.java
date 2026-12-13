package com.sprint.mission.discodeit.service;

import com.sprint.mission.discodeit.dto.BinaryContentCreateRequest;
import com.sprint.mission.discodeit.dto.MessageCreateRequest;
import com.sprint.mission.discodeit.dto.MessageUpdateRequest;
import com.sprint.mission.discodeit.entity.Message;

import java.util.List;
import java.util.UUID;

public interface MessageService {
    /// Create
    Message create(MessageCreateRequest request, List<BinaryContentCreateRequest> attachments);

    /// Read
    Message findById(UUID id);

    List<Message> findAllByChannelId(UUID channelId);

    /// Update
    Message update(UUID id, MessageUpdateRequest request);

    /// Delete
    void delete(UUID id);
}
