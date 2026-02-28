package com.techmonks.blogs.featureflags.internal;

import com.techmonks.blogs.featureflags.FeatureFlag;
import com.techmonks.blogs.featureflags.FeatureFlags;
import com.techmonks.blogs.featureflags.FeatureFlagChanged;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Internal implementation of the FeatureFlags API.
 * Kept package-private/internal to prevent direct instantiation/coupling from
 * other modules.
 */
@Service
class DefaultFeatureFlags implements FeatureFlags {

    private final Map<String, FeatureFlag> flags = new ConcurrentHashMap<>();
    private final ApplicationEventPublisher events;

    DefaultFeatureFlags(ApplicationEventPublisher events, FeatureFlagsProperties properties) {
        this.events = events;
        // Seed flags from application-features.yml
        if (properties.flags() != null) {
            properties.flags().forEach((key, val) -> {
                flags.put(key, new FeatureFlag(key, val.enabled(), val.description()));
            });
        }
    }

    @Override
    public boolean isEnabled(String featureName) {
        return getFeatureFlag(featureName)
                .map(FeatureFlag::enabled)
                .orElse(false);
    }

    @Override
    public Optional<FeatureFlag> getFeatureFlag(String featureName) {
        return Optional.ofNullable(flags.get(featureName));
    }

    /**
     * Updates an existing flag state and publishes an event.
     * 
     * @param featureName Name of the feature flag
     * @param enabled     New state
     */
    void updateFlag(String featureName, boolean enabled) {
        FeatureFlag existing = flags.get(featureName);
        if (existing != null && existing.enabled() != enabled) {
            FeatureFlag updated = new FeatureFlag(featureName, enabled, existing.description());
            flags.put(featureName, updated);
            events.publishEvent(new FeatureFlagChanged(featureName, enabled));
        }
    }
}
