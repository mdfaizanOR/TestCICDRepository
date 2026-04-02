package Tests;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

public class DataReader {

    public List<HashMap<String, String>> getJSONDatatoMap(String filepath) throws IOException {

        // Read JSON file as String
        String jsonContent = FileUtils.readFileToString(
                new File(filepath), StandardCharsets.UTF_8);

        // Convert JSON String to List<HashMap<String,String>>
        ObjectMapper mapper = new ObjectMapper();

        List<HashMap<String, String>> data =
                mapper.readValue(jsonContent,
                        new TypeReference<List<HashMap<String, String>>>() {});

        return data;
    }
}