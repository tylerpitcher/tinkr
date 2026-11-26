package com.tylerpitcher.tinkr.engine.sdk;

import java.util.List;

/**
 * Defines a step that depends on other steps completing before it can run.
 *
 * <p>Implementations declare their dependencies by providing the classes
 * of the steps that must successfully complete before this step runs.</p>
 *
 * @param <T> the type of options required to run the step
 * @see Step
 */
public interface DependentStep<T> extends Step<T> {

    /**
     * Returns the steps that must successfully complete before this step
     * can run.
     *
     * @return the classes of the dependent step's prerequisites
     */
    List<Class<? extends Step<?>>> dependencies();

}
