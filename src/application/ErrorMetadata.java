package application;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Stores metadata for a unique error code found in log files.
 * Records the filenames, line numbers, and total frequency
 * of each error code occurrence.
 *
 * @author Sanjana Dhaka
 * @version 1.0
 */
public class ErrorMetadata implements Serializable {

    private static final long serialVersionUID = 1L;

    private String errorCode;
    private Map<String, List<Integer>> fileOccurrences;
    private int frequency;

    /**
     * Constructs metadata for a specific error code.
     *
     * @param errorCode the unique error code
     */
    public ErrorMetadata(String errorCode) {
        this.errorCode = errorCode;
        this.fileOccurrences = new LinkedHashMap<>();
        this.frequency = 0;
    }

    /**
     * Records an occurrence of this error code.
     *
     * @param fileName the name of the log file
     * @param lineNumber the line number where the error occurred
     */
    public void addOccurrence(String fileName, int lineNumber) {
        fileOccurrences.computeIfAbsent(fileName,
                key -> new ArrayList<>()).add(lineNumber);

        frequency++;
    }

    /**
     * Returns the error code.
     *
     * @return the error code
     */
    public String getErrorCode() {
        return errorCode;
    }

    /**
     * Returns the filenames and corresponding line numbers.
     *
     * @return an unmodifiable map of file occurrences
     */
    public Map<String, List<Integer>> getFileOccurrences() {
        Map<String, List<Integer>> copy = new LinkedHashMap<>();

        for (Map.Entry<String, List<Integer>> entry
                : fileOccurrences.entrySet()) {
            copy.put(entry.getKey(),
                    Collections.unmodifiableList(
                            new ArrayList<>(entry.getValue())));
        }

        return Collections.unmodifiableMap(copy);
    }

    /**
     * Returns the total number of occurrences.
     *
     * @return the total frequency
     */
    public int getFrequency() {
        return frequency;
    }
}

