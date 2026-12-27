package utils.files;

import java.io.File;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class JsonFileStorage {
    private final ObjectMapper mapper;
    private final File DATA_DIR = new File("data/");

    public JsonFileStorage(){
        this.mapper = new ObjectMapper();
    }

    public void save(String filename, Object value){
        File file = new File(this.DATA_DIR, filename + ".json");
        if(!DATA_DIR.exists()) DATA_DIR.mkdirs();

        this.mapper.writerWithDefaultPrettyPrinter()
            .writeValue(file, value);

        System.out.printf("File saved: %s\n", file.toString());
    }

    public <T> T load(String filename, Class<T> type){
        File file = new File(this.DATA_DIR, filename + ".json");

        if(!file.exists()){
            return null;
        }

        var data = this.mapper.readValue(file, type);

        System.out.printf("File loaded: %s\n", file.toString());
        return data;
    }

    public <T> T load(String filename, TypeReference<T> type){
        File file = new File(this.DATA_DIR, filename + ".json");

        if(!file.exists()){
            return null;
        }

        var data = this.mapper.readValue(file, type);
        
        System.out.printf("File loaded: %s", file.toString());
        return data;
    }
}
