/*
 * Copyright 2026
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tylerpitcher.tinkr.step;

import com.tngtech.archunit.core.domain.JavaModifier;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.lang.Priority;
import com.tngtech.archunit.lang.syntax.ArchRuleDefinition;
import com.tylerpitcher.tinkr.step.process.ProcessCommandStep;

/**
 * Architectural rules for the steps module.
 *
 * <p>These rules enforce design conventions, API visibility,
 * and dependency constraints to maintain architectural consistency.</p>
 */
@AnalyzeClasses(packagesOf = ArchitectureTest.class)
class ArchitectureTest {

    @ArchTest
    static final ArchRule PUBLIC_CLASSES_SHOULD_BE_PUBLIC_API =
            ArchRuleDefinition.priority(Priority.HIGH)
                    .classes().that().arePublic()
                    .and().doNotHaveFullyQualifiedName(ProcessCommandStep.class.getName())
                    .should().beInterfaces()
                    .orShould().beAssignableTo(Throwable.class)
                    .orShould().haveModifier(JavaModifier.FINAL)
                    .as("Public classes should be intended for use by consumers");

    @ArchTest
    static final ArchRule LOMBOK_SHOULD_NOT_BE_USED =
            ArchRuleDefinition.priority(Priority.MEDIUM)
                    .noClasses()
                    .should().dependOnClassesThat()
                    .resideInAnyPackage("lombok..")
                    .as("Explicit code should be preferred over Lombok");

    @ArchTest
    static final ArchRule TEST_CLASSES_SHOULD_NOT_BE_PUBLIC =
            ArchRuleDefinition.priority(Priority.HIGH)
                    .classes()
                    .that().haveSimpleNameEndingWith("Test")
                    .should().notBePublic()
                    .as("Test classes should not be public");
}
