package YatraAutomation.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.IOException;

public class TestDataManager {
    private static final Logger logger = LogManager.getLogger(TestDataManager.class);
    private static ObjectMapper objectMapper = new ObjectMapper();

    public static JsonNode getTestData(String fileName) {
        try {
            String testDataPath = ConfigManager.getProperty("testDataPath", "src/test/resources/testdata/");
            File file = new File(testDataPath + fileName);
            JsonNode testData = objectMapper.readTree(file);
            logger.info("Test data loaded from file: " + fileName);
            return testData;
        } catch (IOException e) {
            logger.error("Error loading test data from file: " + fileName + " - " + e.getMessage());
            return null;
        }
    }

    public static String getTestDataValue(String fileName, String key) {
        JsonNode testData = getTestData(fileName);
        if (testData != null && testData.has(key)) {
            String value = testData.get(key).asText();
            logger.info("Retrieved test data value for key '" + key + "': " + value);
            return value;
        }
        logger.warn("Test data value not found for key: " + key);
        return null;
    }

    public static JsonNode getTestDataArray(String fileName, String arrayKey) {
        JsonNode testData = getTestData(fileName);
        if (testData != null && testData.has(arrayKey)) {
            JsonNode array = testData.get(arrayKey);
            logger.info("Retrieved test data array for key: " + arrayKey);
            return array;
        }
        logger.warn("Test data array not found for key: " + arrayKey);
        return null;
    }
}
