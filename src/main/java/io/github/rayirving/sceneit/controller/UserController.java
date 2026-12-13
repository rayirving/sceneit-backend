package io.github.rayirving.sceneit.controller;

import io.github.rayirving.sceneit.dto.request.CreateProfileRequest;
import io.github.rayirving.sceneit.dto.request.EditProfileRequest;
import io.github.rayirving.sceneit.dto.response.UserResponse;
import io.github.rayirving.sceneit.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/me")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse createProfile(
            @RequestHeader("test-uid") String firebaseUid,
            @Valid @RequestBody CreateProfileRequest request
    ) {
        return userService.createProfile(firebaseUid, request);
    }

    @GetMapping("/me")
    public UserResponse getMe(@RequestHeader("test-uid") String firebaseUid) {
        return userService.getMe(firebaseUid);
    }

    @PatchMapping("/me")
    public UserResponse editProfile(
            @RequestHeader("test-uid") String firebaseUid,
            @Valid @RequestBody EditProfileRequest request
    ) {
        return userService.updateProfile(firebaseUid, request);
    }
}