package ro.linkforge.core.link;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.Instant;

public record CreateLinkRequest(
        @NotBlank
        @Size(max = 2048)
        String originalURL,
        @Pattern(regexp = "[A-Za-z0-9_-]{3,32}") String customAlias,
        @Future Instant expiresAt
) {}