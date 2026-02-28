package com.techmonks.blogs.featureflags;

/**
 * Event published when a feature flag's state changes.
 */
public record FeatureFlagChanged(String featureName, boolean enabled) {
}
