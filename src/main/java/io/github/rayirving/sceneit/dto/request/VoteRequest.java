package io.github.rayirving.sceneit.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record VoteRequest(
        @NotNull @Pattern(regexp = "L|DL") String type
) {
}
