/*
 * Copyright 2026 Kamran Zafar
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.kamranzafar.flipjack;

import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Thread-safe, mutable toggles held in memory. Useful for tests, admin endpoints and simple apps.
 */
public final class InMemoryFeatureToggles implements FeatureToggles {

    private final Map<String, Boolean> toggles = new ConcurrentHashMap<>();
    private final boolean defaultEnabled;

    /**
     * Starts empty, with features off until set.
     */
    public InMemoryFeatureToggles() {
        this(false);
    }

    /**
     * Starts empty.
     *
     * @param defaultEnabled the state of features that have not been set
     */
    public InMemoryFeatureToggles(boolean defaultEnabled) {
        this.defaultEnabled = defaultEnabled;
    }

    /**
     * Starts with the given toggles set.
     *
     * @param initial toggle states keyed by feature name
     * @param defaultEnabled the state of features that have not been set
     */
    public InMemoryFeatureToggles(Map<String, Boolean> initial, boolean defaultEnabled) {
        this(defaultEnabled);
        toggles.putAll(initial);
    }

    @Override
    public boolean isEnabled(String feature) {
        return toggles.getOrDefault(feature, defaultEnabled);
    }

    @Override
    public Optional<Set<String>> knownFeatures() {
        return Optional.of(Set.copyOf(toggles.keySet()));
    }

    /**
     * Turns {@code feature} on or off.
     *
     * @param feature the feature to set
     * @param enabled its new state
     * @return this, for chaining
     */
    public InMemoryFeatureToggles set(String feature, boolean enabled) {
        toggles.put(feature, enabled);
        return this;
    }

    /**
     * Turns {@code feature} on.
     *
     * @param feature the feature to enable
     * @return this, for chaining
     */
    public InMemoryFeatureToggles enable(String feature) {
        return set(feature, true);
    }

    /**
     * Turns {@code feature} off.
     *
     * @param feature the feature to disable
     * @return this, for chaining
     */
    public InMemoryFeatureToggles disable(String feature) {
        return set(feature, false);
    }

    /**
     * Removes the explicit setting so the feature falls back to the default.
     *
     * @param feature the feature to reset
     * @return this, for chaining
     */
    public InMemoryFeatureToggles reset(String feature) {
        toggles.remove(feature);
        return this;
    }

    /**
     * Snapshot of explicitly set toggles.
     *
     * @return an unmodifiable copy, keyed by feature name
     */
    public Map<String, Boolean> snapshot() {
        return Map.copyOf(toggles);
    }
}
