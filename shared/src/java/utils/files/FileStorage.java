package utils.files;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

import models.Champion;
import utils.apirequests.APIClient;

public class FileStorage {
    // TODO: use this in ChampionCard.java
    public static void downloadImages(List<Champion> champions, APIClient client, String gameVersion){
        File imageDir = new File("data/images/");

        if(!imageDir.mkdirs() && !imageDir.isDirectory()){
            System.out.printf("Directory creation failed: %s\n", imageDir.getAbsolutePath());
            return;
        }

        for(Champion c : champions){
            File file = new File(imageDir, c.getImage());
            if(!file.exists()){
                byte[] image = client.getChampionImage(gameVersion, c.getImage());
                if(image == null){
                    continue;
                }
                try{
                    Files.write(file.toPath(), image);
                    System.out.printf("File saved: %s\n", file.getAbsolutePath());
                }
                catch(IOException e){
                    e.printStackTrace();
                }
            }
        }
    }
}
