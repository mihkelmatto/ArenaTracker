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

    public void save(FilePaths filename, Object value){
        File file = new File(DATA_DIR, filename.value());

        if(!DATA_DIR.exists()) DATA_DIR.mkdirs();
        if(value == null){
            System.out.println("saving json failed: value is null");
            return;
        }

        mapper.writerWithDefaultPrettyPrinter()
            .writeValue(file, value);

        System.out.printf("File saved: %s\n", file.toString());
    }

    public <T> T load(FilePaths filename, Class<T> type){
        File file = new File(DATA_DIR, filename.value());

        if(!file.exists()){
            return null;
        }

        var data = mapper.readValue(file, type);

        System.out.printf("File loaded: %s\n", file.toString());
        return data;
    }

    public <T> T load(FilePaths filename, TypeReference<T> type){
        File file = new File(DATA_DIR, filename.value());

        if(!file.exists()){
            return null;
        }

        var data = mapper.readValue(file, type);
        
        System.out.printf("File loaded: %s\n", file.toString());
        return data;
    }
}
