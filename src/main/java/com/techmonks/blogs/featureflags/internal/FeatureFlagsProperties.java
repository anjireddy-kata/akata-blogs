package com.techmonks.blogs.featureflags.internal;

import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.util.Map;

@ConfigurationProperties(prefix = "features")
@Validated
public record FeatureFlagsProperties(
        @NotNull Map<String, FlagProperties> flags) {
    public record FlagProperties(
            boolean enabled,
            String description) {
    }
}
