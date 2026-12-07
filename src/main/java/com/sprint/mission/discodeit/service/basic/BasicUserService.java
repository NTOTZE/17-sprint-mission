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
    public User create(String name, String imageUrl, String email, String password) {
        Instant now = Instant.now();
        return userRepository.save(new User(name, imageUrl, email, password, now, now));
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
    public User update(UUID id, String name, String imageUrl, String email, String password) {
        User entity = userRepository.findById(id).update(name, imageUrl, email, password, Instant.now());
        return userRepository.save(entity);
    }

    @Override
    public void delete(UUID id) {
        userRepository.delete(id);
    }
}
