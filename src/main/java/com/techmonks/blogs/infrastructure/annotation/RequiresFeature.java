package com.techmonks.blogs.infrastructure.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Annotation to mark a method or class that requires a specific feature flag to
 * be enabled.
 */
@Target({ ElementType.METHOD, ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface RequiresFeature {
    /**
     * The name of the feature flag required.
     * 
     * @return the feature flag name
     */
    String value();
}
