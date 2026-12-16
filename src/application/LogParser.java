package application;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * Reads log files and extracts error codes and their locations.
 * Each valid error code is recorded with its filename and line number.
 *
 * @author Sanjana Dhaka
 * @version 1.0
 */
public class LogParser {

    private static final Pattern ERROR_CODE_PATTERN =
            Pattern.compile("[A-Za-z]+-\\d{4}");

    /**
     * Constructs a LogParser.
     */
    public LogParser() {
    }

    /**
     * Reads a log file and creates metadata for its error codes.
     *
     * @param filePath the path of the log file
     * @return a map containing error codes and their metadata
     * @throws IOException if the file cannot be read
     */
    public Map<String, ErrorMetadata> parseLogFile(String filePath)
            throws IOException {

        Map<String, ErrorMetadata> errorRecords = new LinkedHashMap<>();

        parseLogFile(filePath, errorRecords);

        return errorRecords;
    }

    /**
     * Reads a log file and adds its error occurrences to an existing map.
     *
     * @param filePath the path of the log file
     * @param errorRecords the map containing existing error metadata
     * @throws IOException if the file cannot be read
     */
    public void parseLogFile(String filePath,
            Map<String, ErrorMetadata> errorRecords)
            throws IOException {

        String fileName = Path.of(filePath).getFileName().toString();

        try (BufferedReader reader =
                Files.newBufferedReader(Path.of(filePath))) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {

                lineNumber++;

                String trimmedLine = line.trim();

                if (trimmedLine.isEmpty()) {
                    continue;
                }

                String[] parts = trimmedLine.split("\\s+", 2);

                String errorCode = parts[0];

                if (ERROR_CODE_PATTERN.matcher(errorCode).matches()) {

                    ErrorMetadata metadata =
                            errorRecords.computeIfAbsent(
                                    errorCode,
                                    ErrorMetadata::new);

                    metadata.addOccurrence(fileName, lineNumber);
                }
            }
        }
    }
}

