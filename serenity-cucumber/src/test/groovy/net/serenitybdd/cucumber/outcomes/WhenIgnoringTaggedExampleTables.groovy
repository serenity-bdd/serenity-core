package net.serenitybdd.cucumber.outcomes

import net.serenitybdd.cucumber.integration.TaggedExampleTablesWithIgnoredExamplesScenarios
import net.thucydides.model.domain.TestResult
import net.thucydides.model.reports.OutcomeFormat
import net.thucydides.model.reports.TestOutcomeLoader
import org.assertj.core.util.Files
import spock.lang.Specification

import static io.cucumber.junit.CucumberRunner.serenityRunnerForCucumberTestRunner

class WhenIgnoringTaggedExampleTables extends Specification {

    File outputDirectory

    def setup() {
        outputDirectory = Files.newTemporaryFolder()
    }

    /*
          @ignore
          Scenario Outline: An ignored outline with tagged example tables
            ...
            @small
            Examples: Small numbers   (2 rows)
            @big
            Examples: Big numbers     (2 rows)
     */
    def "an ignored scenario outline with tagged example tables should be reported as ignored, not skipped"() {
        given:
            def runtime = serenityRunnerForCucumberTestRunner(TaggedExampleTablesWithIgnoredExamplesScenarios.class, outputDirectory)

        when:
            runtime.run()
            def outcomes = new TestOutcomeLoader().forFormat(OutcomeFormat.JSON).loadFrom(outputDirectory)

        then: "there is a single outcome for the outline"
            outcomes.size() == 1
        and: "it is ignored"
            outcomes[0].result == TestResult.IGNORED
        and: "every example is recorded and none of them is reported as skipped"
            outcomes[0].testSteps.size() == 4
            outcomes[0].testSteps.every { it.result == TestResult.IGNORED }
            !outcomes[0].dataTable.rows.any { it.result == TestResult.SKIPPED }
    }
}
