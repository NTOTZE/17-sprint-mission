package com.sprint.mission.discodeit.service.basic;

import com.sprint.mission.discodeit.entity.Channel;
import com.sprint.mission.discodeit.entity.ChannelType;
import com.sprint.mission.discodeit.repository.ChannelRepository;
import com.sprint.mission.discodeit.service.ChannelService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class BasicChannelService implements ChannelService {
    private final ChannelRepository channelRepository;

    @Override
    public Channel create(ChannelType type, String name, String description) {
        return channelRepository.save(new Channel(type, name, description, Instant.now()));
    }

    @Override
    public Channel findById(UUID id) {
        Channel entity = channelRepository.findById(id);
        if(entity == null)
            throw new NoSuchElementException("유효하지 않은 id");

        return entity;
    }

    @Override
    public List<Channel> findAllById(List<UUID> ids) {
        List<UUID> uniqueIds  = ids.stream().distinct().toList();
        List<Channel> entities = channelRepository.findAllById(uniqueIds);

        if(entities.size() != uniqueIds.size())
            throw new NoSuchElementException("유효하지 않은 id가 포함되어 있음");

        return entities;
    }

    @Override
    public List<Channel> findAll() {
        return channelRepository.findAll();
    }

    @Override
    public Channel update(UUID id, ChannelType type, String name, String description) {
        Channel entity = channelRepository.findById(id);
        if(entity == null)
            throw new NoSuchElementException("유효하지 않은 id");

        return channelRepository.save(entity.update(type, name, description, Instant.now()));
    }

    @Override
    public void delete(UUID id) {
        channelRepository.delete(id);
    }
}
