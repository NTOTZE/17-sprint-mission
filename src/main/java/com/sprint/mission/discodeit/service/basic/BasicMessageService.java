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
import java.util.NoSuchElementException;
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
            throw new IllegalArgumentException("authorId가 유효하지 않음");
        if (channelRepository.findById(channelId) == null)
            throw new IllegalArgumentException("channelId가 유효하지 않음");

        // TODO : 첨부파일 입력
        return messageRepository.save(new Message(content, authorId, channelId, List.of(), Instant.now()));
    }

    @Override
    public Message findById(UUID id) {
        Message entity = messageRepository.findById(id);
        if(entity == null)
            throw new NoSuchElementException("유효하지 않은 id");

        return entity;
    }

    @Override
    public List<Message> findAllById(List<UUID> ids) {
        List<UUID> uniqueIds  = ids.stream().distinct().toList();
        List<Message> entities = messageRepository.findAllById(uniqueIds);

        if(entities.size() != uniqueIds.size())
            throw new NoSuchElementException("유효하지 않은 id가 포함되어 있음");

        return entities;
    }

    @Override
    public List<Message> findAll() {
        return messageRepository.findAll();
    }

    @Override
    public Message update(UUID id, String content, UUID authorId, UUID channelId) {
        Message entity = messageRepository.findById(id);
        if(entity == null)
            throw new NoSuchElementException("유효하지 않은 id");

        // TODO : 첨부파일 입력
        return messageRepository.save(entity.update(content, authorId, channelId, List.of(), Instant.now()));
    }

    @Override
    public void delete(UUID id) {
        messageRepository.delete(id);
    }
}
