package com.techmonks.blogs.featureflags;

import java.util.Optional;

/**
 * Public API for accessing feature flags across modules.
 */
public interface FeatureFlags {

    /**
     * Checks if a specific feature flag is enabled.
     * 
     * @param featureName the name of the feature flag
     * @return true if enabled, false otherwise.
     */
    boolean isEnabled(String featureName);

    /**
     * Retrieves the details of a feature flag.
     * 
     * @param featureName the name of the feature flag
     * @return an Optional containing the FeatureFlag if found.
     */
    Optional<FeatureFlag> getFeatureFlag(String featureName);
}
