package com.sprint.mission.discodeit.repository.jcf;

import com.sprint.mission.discodeit.entity.Channel;
import com.sprint.mission.discodeit.repository.ChannelRepository;

import java.util.*;
import java.util.stream.Collectors;

public class JCFChannelRepository implements ChannelRepository {
    private final Map<UUID, Channel> data = new HashMap<>();
    private static JCFChannelRepository instance;

    private JCFChannelRepository() {
    }

    public static JCFChannelRepository getInstance() {
        return (instance == null) ? instance = new JCFChannelRepository() : instance;
    }

    @Override
    public Channel save(Channel entity) {
        Objects.requireNonNull(entity, "Channel은 null일 수 없음.");

        data.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public Channel findById(UUID id) {
        return data.get(id);
    }

    @Override
    public List<Channel> findAllById(List<UUID> ids) {
        return ids.stream()
                .map(data::get)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    @Override
    public List<Channel> findAll() {
        return data.values().stream().toList();
    }

    @Override
    public boolean delete(UUID id) {
        return data.remove(id) != null;
    }
}
