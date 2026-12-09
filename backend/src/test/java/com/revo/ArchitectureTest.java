package com.revo;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.dependencies.SlicesRuleDefinition.slices;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;
import java.util.List;

/** Module boundaries from Blueprint chapter 4. Modules may still be empty. */
@AnalyzeClasses(packages = "com.revo", importOptions = ImportOption.DoNotIncludeTests.class)
class ArchitectureTest {

    private static final List<String> BUSINESS_MODULES =
            List.of(
                    "identity",
                    "plan",
                    "capture",
                    "knowledge",
                    "exercise",
                    "review",
                    "assistant",
                    "telegram",
                    "progress");

    @ArchTest
    static void modulesAreUsedOnlyThroughTheirApi(JavaClasses classes) {
        for (String module : BUSINESS_MODULES) {
            String root = "com.revo." + module;
            noClasses()
                    .that()
                    .resideOutsideOfPackage(root + "..")
                    .should()
                    .dependOnClassesThat()
                    .resideInAnyPackage(
                            root + ".domain..", root + ".application..", root + ".infra..")
                    .check(classes);
        }
    }

    @ArchTest
    static final ArchRule platformDoesNotDependOnBusinessModules =
            noClasses()
                    .that()
                    .resideInAPackage("com.revo.platform..")
                    .should()
                    .dependOnClassesThat()
                    .resideInAnyPackage(
                            BUSINESS_MODULES.stream()
                                    .map(module -> "com.revo." + module + "..")
                                    .toArray(String[]::new));

    @ArchTest
    static final ArchRule modulesHaveNoCycles =
            slices().matching("com.revo.(*)..").should().beFreeOfCycles();
}
