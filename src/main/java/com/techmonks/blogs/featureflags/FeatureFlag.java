package com.techmonks.blogs.featureflags;

/**
 * Represents a feature flag with its state.
 */
public record FeatureFlag(String name, boolean enabled, String description) {
}
