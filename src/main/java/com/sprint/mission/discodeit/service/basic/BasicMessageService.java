package com.sprint.mission.discodeit.service.basic;

import com.sprint.mission.discodeit.entity.Message;
import com.sprint.mission.discodeit.repository.ChannelRepository;
import com.sprint.mission.discodeit.repository.MessageRepository;
import com.sprint.mission.discodeit.repository.UserRepository;
import com.sprint.mission.discodeit.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class BasicMessageService implements MessageService {
    private final MessageRepository messageRepository;
    private final ChannelRepository channelRepository;
    private final UserRepository userRepository;

    @Override
    public Message create(String content, UUID authorId, UUID channelId) {
        if (userRepository.findById(authorId) == null)
            return null;
        if (channelRepository.findById(channelId) == null)
            return null;
        // TODO : 첨부파일 입력
        return messageRepository.save(new Message(content, authorId, channelId, List.of(), Instant.now()));
    }

    @Override
    public Message findById(UUID id) {
        return messageRepository.findById(id);
    }

    @Override
    public List<Message> findAllById(List<UUID> ids) {
        return messageRepository.findAllById(ids);
    }

    @Override
    public List<Message> findAll() {
        return messageRepository.findAll();
    }

    @Override
    public Message update(UUID id, String content, UUID authorId, UUID channelId) {
        // TODO : 첨부파일 입력
        Message entity = messageRepository.findById(id).update(content, authorId, channelId, List.of(), Instant.now());
        return messageRepository.save(entity);
    }

    @Override
    public void delete(UUID id) {
        messageRepository.delete(id);
    }
}
