package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class JsonDataReader {
    private static JsonNode rootNode;

    static {
        try {
            ObjectMapper mapper = new ObjectMapper();
            rootNode = mapper.readTree(new File("src/test/resources/testdata/testData.json"));
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load testData.json file!");
        }
    }

    public static String getTestData(String parentKey, String childKey) {
        return rootNode.path(parentKey).path(childKey).asText();
    }
}
