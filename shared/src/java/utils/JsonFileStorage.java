package utils;

import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;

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
            copyTemplate(filename);
        }

        var data = this.mapper.readValue(file, type);

        System.out.printf("File loaded: %s", file.toString());
        return data;
    }

    public <T> T load(String filename, TypeReference<T> type){
        File file = new File(this.DATA_DIR, filename + ".json");

        if(!file.exists()){
            copyTemplate(filename);
        }

        var data = this.mapper.readValue(file, type);
        
        System.out.printf("File loaded: %s", file.toString());
        return data;
    }

    private void copyTemplate(String filename){
        File file = new File(this.DATA_DIR, filename + ".json");
        File template = new File(this.DATA_DIR, filename + "Template.json");
        try{
            Files.copy(template.toPath(), file.toPath());
        }
        catch(IOException e){
            throw new UncheckedIOException(e.getMessage(), e);
        }
    }
}
