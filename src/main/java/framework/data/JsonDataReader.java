package framework.data;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public final class JsonDataReader {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private JsonDataReader() {}

    public static JsonNode readJson(String relativePath) {
        try {
            return OBJECT_MAPPER.readTree(new File(relativePath));
        } catch (IOException e) {
            throw new RuntimeException("Unable to read JSON test data from: " + relativePath, e);
        }
    }
}
