package com.techmonks.blogs.infrastructure.aspect;

import com.techmonks.blogs.featureflags.FeatureFlags;
import com.techmonks.blogs.infrastructure.annotation.RequiresFeature;
import com.techmonks.blogs.infrastructure.exception.FeatureNotEnabledException;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

@Aspect
@Component
public class FeatureGateAspect {

    private final FeatureFlags featureFlags;

    public FeatureGateAspect(FeatureFlags featureFlags) {
        this.featureFlags = featureFlags;
    }

    @Before("@within(com.techmonks.blogs.infrastructure.annotation.RequiresFeature) || @annotation(com.techmonks.blogs.infrastructure.annotation.RequiresFeature)")
    public void checkFeature(JoinPoint joinPoint) {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();

        RequiresFeature requiresFeature = method.getAnnotation(RequiresFeature.class);
        if (requiresFeature == null) {
            requiresFeature = joinPoint.getTarget().getClass().getAnnotation(RequiresFeature.class);
        }

        if (requiresFeature != null) {
            String featureName = requiresFeature.value();
            if (!featureFlags.isEnabled(featureName)) {
                throw new FeatureNotEnabledException(featureName + " feature is currently unavailable.");
            }
        }
    }
}
