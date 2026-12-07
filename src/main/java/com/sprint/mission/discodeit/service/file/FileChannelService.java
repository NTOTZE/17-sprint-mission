package com.sprint.mission.discodeit.service.file;

import com.sprint.mission.discodeit.entity.ChannelType;
import com.sprint.mission.discodeit.utils.SerializedFileStore;
import com.sprint.mission.discodeit.entity.Channel;
import com.sprint.mission.discodeit.service.ChannelService;

import java.nio.file.Path;
import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

public class FileChannelService implements ChannelService {
    private static final String DIRECTORY_NAME = "channels";
    private static final String PRE_FIX = "channel_";
    private static final String POST_FIX = ".ser";

    public FileChannelService() {
    }

    /// / ChannelService Interface Override (CRUD)

    @Override
    public Channel create(ChannelType type, String name, String description) {
        Channel entity = new Channel(type, name, description, Instant.now());
        return SerializedFileStore.serialize(entity, getPath(entity.getId()));
    }

    @Override
    public Channel findById(UUID id) {
        return SerializedFileStore.deserialize(Channel.class, getPath(id));
    }

    @Override
    public List<Channel> findAllById(List<UUID> ids) {
        return ids.stream()
                .distinct()
                .map(this::getPath)
                .map(path -> SerializedFileStore.deserialize(Channel.class, path))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    @Override
    public List<Channel> findAll() {
        return SerializedFileStore.findAllByDirectory(getPath()).stream()
                .filter(path -> path.getFileName().toString().startsWith(PRE_FIX))
                .filter(path -> path.getFileName().toString().endsWith(POST_FIX))
                .map(path -> SerializedFileStore.deserialize(Channel.class, path))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }


    @Override
    public Channel update(UUID id, ChannelType type, String name, String description) {
        Channel entity = findById(id).update(type, name, description, Instant.now());
        return SerializedFileStore.serialize(entity, getPath(id));
    }

    @Override
    public void delete(UUID id) {
        SerializedFileStore.deleteFile(getPath(id));
    }

    private Path getPath() {
        return SerializedFileStore.DATA_HOME.resolve(DIRECTORY_NAME);
    }

    private Path getPath(UUID id) {
        return getPath().resolve(PRE_FIX + id + POST_FIX);
    }
}
