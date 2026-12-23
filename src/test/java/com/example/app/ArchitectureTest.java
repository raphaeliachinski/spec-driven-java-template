package com.example.app;

import com.tngtech.archunit.core.domain.Dependency;
import com.tngtech.archunit.core.domain.JavaClass;
import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.lang.ArchCondition;
import com.tngtech.archunit.lang.ConditionEvents;
import com.tngtech.archunit.lang.SimpleConditionEvent;
import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

/** Checks the ARCH rules in docs/mandatory-requirements.md. */
class ArchitectureTest {

    private static final String BASE = ArchitectureTest.class.getPackageName();

    private static final JavaClasses CLASSES = new ClassFileImporter()
            .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
            .importPackages(BASE);

    /** ARCH-2 and ARCH-3. */
    @Test
    void domainDependsOnlyOnJavaAndOnDomain() {
        classes().that().resideInAPackage(BASE + ".*.domain..")
                .should().onlyDependOnClassesThat().resideInAnyPackage("java..", BASE + ".*.domain..")
                .allowEmptyShould(true)
                .check(CLASSES);
    }

    /** ARCH-2. */
    @Test
    void applicationDoesNotDependOnAdapters() {
        noClasses().that().resideInAPackage(BASE + ".*.application..")
                .should().dependOnClassesThat().resideInAPackage(BASE + ".*.adapter..")
                .allowEmptyShould(true)
                .check(CLASSES);
    }

    /** ARCH-5. */
    @Test
    void contextsMeetOnlyThroughTheApplicationLayer() {
        classes().that().resideInAPackage(BASE + ".*..")
                .should(useOtherContextsOnlyThroughTheirApplicationLayer())
                .allowEmptyShould(true)
                .check(CLASSES);
    }

    private static ArchCondition<JavaClass> useOtherContextsOnlyThroughTheirApplicationLayer() {
        return new ArchCondition<>("use other contexts only through their application layer") {
            @Override
            public void check(JavaClass origin, ConditionEvents events) {
                for (Dependency dependency : origin.getDirectDependenciesFromSelf()) {
                    JavaClass target = dependency.getTargetClass().getBaseComponentType();
                    boolean allowed = contextOf(target).isEmpty()
                            || contextOf(target).equals(contextOf(origin))
                            || target.getPackageName().startsWith(BASE + "." + contextOf(target) + ".application");
                    if (!allowed) {
                        events.add(SimpleConditionEvent.violated(origin, dependency.getDescription()));
                    }
                }
            }
        };
    }

    /** The first package segment below the base package, or an empty string outside any context. */
    private static String contextOf(JavaClass javaClass) {
        String prefix = BASE + ".";
        if (!javaClass.getPackageName().startsWith(prefix)) {
            return "";
        }
        return javaClass.getPackageName().substring(prefix.length()).split("\\.")[0];
    }
}
