package reporting

import java.nio.charset.StandardCharsets
import java.text.SimpleDateFormat

class SitReportWriter {
    private static final String SIT_SPREADSHEET_URL = 'https://docs.google.com/spreadsheets/d/1WpOkIVpY8mKGq78zX8r4_7jWyl-eBopVCcbHd5lLV9g/edit?usp=sharing'
    private static final String CSV_HEADER = 'Executed At,Suite Name,Test Case ID,Status,Duration (ms),Message'

    static void appendCaseResult(String reportFolder,
                                 String suiteName,
                                 String testCaseId,
                                 String status,
                                 long durationMillis,
                                 String message) {
        File sitDir = new File(reportFolder, 'SIT')
        if (!sitDir.exists()) {
            sitDir.mkdirs()
        }

        File csvFile = new File(sitDir, 'SIT_Report.csv')
        File markdownFile = new File(sitDir, 'SIT_Report.md')

        if (!csvFile.exists()) {
            csvFile.write(CSV_HEADER + System.lineSeparator(), StandardCharsets.UTF_8.name())
        }

        String executedAt = timestampNow()
        String safeMessage = sanitize(message)
        String csvRow = [
            escapeCsv(executedAt),
            escapeCsv(suiteName),
            escapeCsv(testCaseId),
            escapeCsv(status),
            escapeCsv(String.valueOf(durationMillis)),
            escapeCsv(safeMessage)
        ].join(',') + System.lineSeparator()

        csvFile.append(csvRow, StandardCharsets.UTF_8.name())

        if (!markdownFile.exists()) {
            markdownFile.write(buildMarkdownHeader(suiteName), StandardCharsets.UTF_8.name())
        }

        String markdownRow = "| ${executedAt} | ${suiteName} | ${testCaseId} | ${status} | ${durationMillis} | ${safeMessage.replace('|', '/')} |${System.lineSeparator()}"
        markdownFile.append(markdownRow, StandardCharsets.UTF_8.name())
    }

    static void writeSuiteSummary(String reportFolder,
                                  String suiteName,
                                  int passed,
                                  int failed,
                                  int error,
                                  int total) {
        File sitDir = new File(reportFolder, 'SIT')
        if (!sitDir.exists()) {
            sitDir.mkdirs()
        }

        File summaryFile = new File(sitDir, 'SIT_Summary.md')
        String content = """# SIT Summary

- Suite: ${suiteName}
- Generated at: ${timestampNow()}
- Total test case: ${total}
- Passed: ${passed}
- Failed: ${failed}
- Error: ${error}
- SIT Spreadsheet: ${SIT_SPREADSHEET_URL}

Refer to `SIT_Report.csv` or `SIT_Report.md` for detail per test case.
"""
        summaryFile.write(content, StandardCharsets.UTF_8.name())
    }

    private static String buildMarkdownHeader(String suiteName) {
        """# SIT Report

- Suite: ${suiteName}
- Generated at: ${timestampNow()}
- SIT Spreadsheet: ${SIT_SPREADSHEET_URL}

| Executed At | Suite | Test Case | Status | Duration (ms) | Message |
| --- | --- | --- | --- | --- | --- |
"""
    }

    private static String timestampNow() {
        new SimpleDateFormat('yyyy-MM-dd HH:mm:ss').format(new Date())
    }

    private static String sanitize(String value) {
        String normalized = value ?: '-'
        normalized.replaceAll(/[\r\n]+/, ' ').trim()
    }

    private static String escapeCsv(String value) {
        "\"${(value ?: '').replace('"', '""')}\""
    }
}
