package com.sprint.mission.discodeit.service.basic;

import com.sprint.mission.discodeit.entity.User;
import com.sprint.mission.discodeit.repository.UserRepository;
import com.sprint.mission.discodeit.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class BasicUserService implements UserService {
    private final UserRepository userRepository;

    @Override
    public User create(String name, String email, String password) {
        // TODO : 프로필 id 입력
        return userRepository.save(new User(name, email, password, null, Instant.now()));
    }

    @Override
    public User findById(UUID id) {
        User entity = userRepository.findById(id);
        if(entity == null)
            throw new NoSuchElementException("유효하지 않은 id");

        return entity;
    }

    @Override
    public List<User> findAllById(List<UUID> ids) {
        List<UUID> uniqueIds  = ids.stream().distinct().toList();
        List<User> entities = userRepository.findAllById(uniqueIds);

        if(entities.size() != uniqueIds.size())
            throw new NoSuchElementException("유효하지 않은 id가 포함되어 있음");

        return entities;
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User update(UUID id, String name, String email, String password) {
        User entity = userRepository.findById(id);
        if(entity == null)
            throw new NoSuchElementException("유효하지 않은 id");

        // TODO : 프로필 id 입력
        return userRepository.save(entity.update(name, email, password, null, Instant.now()));
    }

    @Override
    public void delete(UUID id) {
        userRepository.delete(id);
    }
}
