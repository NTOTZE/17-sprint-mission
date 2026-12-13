package com.sprint.mission.discodeit.repository;

import com.sprint.mission.discodeit.entity.BinaryContent;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BinaryContentRepository {
    String DIRECTORY_NAME = "binaryContents";
    String PRE_FIX = "binaryContent_";
    String POST_FIX = ".ser";

    BinaryContent save(BinaryContent binaryContent);
    Optional<BinaryContent> findById(UUID id);
    List<BinaryContent> findAll();
    boolean existsById(UUID id);
    void deleteById(UUID id);
    List<BinaryContent> findAllByIdIn(List<UUID> ids);
}
