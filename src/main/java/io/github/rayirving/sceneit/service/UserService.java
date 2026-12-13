package io.github.rayirving.sceneit.service;

import io.github.rayirving.sceneit.dto.request.CreateProfileRequest;
import io.github.rayirving.sceneit.dto.request.EditProfileRequest;
import io.github.rayirving.sceneit.dto.response.UserResponse;
import io.github.rayirving.sceneit.entity.User;
import io.github.rayirving.sceneit.exception.ConflictException;
import io.github.rayirving.sceneit.exception.ForbiddenException;
import io.github.rayirving.sceneit.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getCurrentUser(String firebaseUid) {
        return userRepository.findByFirebaseUid(firebaseUid)
                .orElseThrow(() -> new ForbiddenException("Create a profile first"));
    }

    @Transactional
    public UserResponse createProfile(String firebaseUid, CreateProfileRequest request) {
        if (userRepository.existsByFirebaseUid(firebaseUid)) {
            throw new ConflictException("Profile already exists");
        }
        if (userRepository.existsByUsername(request.username())) {
            throw new ConflictException("Username is taken");
        }
        User user = userRepository.save(new User(request.username(), firebaseUid));
        return toResponse(user);
    }

    @Transactional(readOnly = true)
    public UserResponse getMe(String firebaseUid) {
        return toResponse(getCurrentUser(firebaseUid));
    }

    @Transactional
    public UserResponse updateProfile(String firebaseUid, EditProfileRequest request) {
        User user = getCurrentUser(firebaseUid);

        if (user.getUsername().equals(request.username())) {
            return toResponse(user);
        }
        if (userRepository.existsByUsername(request.username())) {
            throw new ConflictException("Username is taken");
        }
        user.setUsername(request.username());
        return toResponse(userRepository.save(user));
    }

    private UserResponse toResponse(User user) {
        return new UserResponse(
                user.getUserId(),
                user.getUsername(),
                user.getCreatedAt()
        );
    }
}
