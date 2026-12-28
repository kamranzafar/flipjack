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

/**
 * Notified of every toggle evaluation; use it for metrics, logging or auditing.
 */
@FunctionalInterface
public interface FeatureToggleListener {

    /**
     * Called for every evaluation.
     *
     * @param feature the evaluated feature
     * @param enabled the result of the evaluation
     */
    void onEvaluated(String feature, boolean enabled);

    /**
     * Called for every evaluation, with the context it was made for. Defaults to ignoring the context.
     *
     * @param feature the evaluated feature
     * @param context the context the evaluation was made for; empty if none
     * @param enabled the result of the evaluation
     */
    default void onEvaluated(String feature, FeatureContext context, boolean enabled) {
        onEvaluated(feature, enabled);
    }
}
