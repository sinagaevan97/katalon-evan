import com.kms.katalon.core.annotation.AfterTestCase
import com.kms.katalon.core.annotation.AfterTestSuite
import com.kms.katalon.core.annotation.BeforeTestCase
import com.kms.katalon.core.annotation.BeforeTestSuite
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.context.TestCaseContext
import com.kms.katalon.core.context.TestSuiteContext

import reporting.SitReportWriter

class SITReportListener {
    private static final Map<String, Long> testStartTime = [:].asSynchronized()
    private static String currentSuiteName = 'Adhoc Execution'
    private static int passedCount = 0
    private static int failedCount = 0
    private static int errorCount = 0
    private static int totalCount = 0

    @BeforeTestSuite
    def beforeTestSuite(TestSuiteContext testSuiteContext) {
        currentSuiteName = extractSuiteName(testSuiteContext?.getTestSuiteId())
        passedCount = 0
        failedCount = 0
        errorCount = 0
        totalCount = 0
        testStartTime.clear()
    }

    @BeforeTestCase
    def beforeTestCase(TestCaseContext testCaseContext) {
        testStartTime.put(testCaseContext.getTestCaseId(), System.currentTimeMillis())
    }

    @AfterTestCase
    def afterTestCase(TestCaseContext testCaseContext) {
        String testCaseId = testCaseContext.getTestCaseId()
        String status = testCaseContext.getTestCaseStatus()
        String message = testCaseContext.getMessage()
        long startedAt = testStartTime.containsKey(testCaseId) ? testStartTime.get(testCaseId) : System.currentTimeMillis()
        long duration = System.currentTimeMillis() - startedAt

        incrementCounter(status)
        totalCount++

        SitReportWriter.appendCaseResult(
            RunConfiguration.getReportFolder(),
            currentSuiteName,
            testCaseId,
            status,
            duration,
            message
        )
    }

    @AfterTestSuite
    def afterTestSuite(TestSuiteContext testSuiteContext) {
        SitReportWriter.writeSuiteSummary(
            RunConfiguration.getReportFolder(),
            currentSuiteName,
            passedCount,
            failedCount,
            errorCount,
            totalCount
        )
    }

    private static void incrementCounter(String status) {
        switch ((status ?: '').toUpperCase()) {
            case 'PASSED':
                passedCount++
                break
            case 'FAILED':
                failedCount++
                break
            default:
                errorCount++
                break
        }
    }

    private static String extractSuiteName(String suiteId) {
        if (!suiteId) {
            return 'Adhoc Execution'
        }

        List<String> parts = suiteId.tokenize('/')
        parts ? parts.last() : suiteId
    }
}
