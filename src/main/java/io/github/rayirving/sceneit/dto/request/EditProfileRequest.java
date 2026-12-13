package io.github.rayirving.sceneit.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EditProfileRequest (
        @NotBlank @Size(max = 30) String username
){
}
