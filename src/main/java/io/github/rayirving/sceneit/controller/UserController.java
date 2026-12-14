package io.github.rayirving.sceneit.controller;

import io.github.rayirving.sceneit.dto.request.CreateProfileRequest;
import io.github.rayirving.sceneit.dto.request.EditProfileRequest;
import io.github.rayirving.sceneit.dto.response.UserResponse;
import io.github.rayirving.sceneit.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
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
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody CreateProfileRequest request
    ) {
        return userService.createProfile(jwt.getSubject(), request);
    }

    @GetMapping("/me")
    public UserResponse getMe(
            @AuthenticationPrincipal Jwt jwt
    ) {
        return userService.getMe(jwt.getSubject());
    }

    @PatchMapping("/me")
    public UserResponse editProfile(
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody EditProfileRequest request
    ) {
        return userService.updateProfile(jwt.getSubject(), request);
    }
}