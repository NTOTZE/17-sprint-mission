package com.sprint.mission.discodeit.service.basic;

import com.sprint.mission.discodeit.entity.User;
import com.sprint.mission.discodeit.repository.UserRepository;
import com.sprint.mission.discodeit.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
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
        return userRepository.findById(id);
    }

    @Override
    public List<User> findAllById(List<UUID> ids) {
        return userRepository.findAllById(ids);
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User update(UUID id, String name, String email, String password) {
        // TODO : 프로필 id 입력
        User entity = userRepository.findById(id).update(name, email, password, null, Instant.now());
        return userRepository.save(entity);
    }

    @Override
    public void delete(UUID id) {
        userRepository.delete(id);
    }
}
