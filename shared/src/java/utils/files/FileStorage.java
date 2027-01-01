package utils.files;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import models.Champion;

public class FileStorage {
    private final File imageDir;

    public FileStorage(){
        this.imageDir = new File(FilePaths.DIR_IMAGE.value());
    }

    private boolean mkdirs(File file, boolean isDir){
        if(!isDir){
            file = file.getParentFile();
        }
        if(file == null){
            return false;
        }
        return file.mkdirs();
    }

    public void saveImage(String filename, byte[] image){
        File imgFile = new File(imageDir, filename);
        mkdirs(imgFile, false);

        if(image == null){
            System.out.printf("saveImage failed: image is null (%s)", filename);
            return;
        }

        try{
            Files.write(imgFile.toPath(), image);
            System.out.printf("File saved: %s\n", imgFile.getAbsolutePath());
        }
        catch(IOException e){
            System.out.printf("saveImage failed: %s, (%s)", e, filename);
        }
    }

    public List<Champion> getMissingImgList(List<Champion> champions){
        List<Champion> missingList = new ArrayList<>();

        for(Champion c : champions){
            File imgFile = new File(imageDir, c.getImage());
            
            if(!imgFile.isFile()){
                missingList.add(c);
            }
        }

        return missingList;
    }

    // returns String[process:PID:port:token:protocol]
    
    public String[] getLCUProperties(String lolPath){
        File file = new File(lolPath, FilePaths.LOCKFILE.value());

        if(!file.exists()){
            System.out.println("Loading LCU properties failed: file not found");
            return null;
        }

        try(Scanner sc = new Scanner(file)){

            String row = sc.nextLine();
            System.out.println("File loaded: lockfile");
            return row.strip().split(":");
        }
        catch(IOException e){
            System.out.printf("Loading LCU properties failed: %s\n", e);
            return null;
        }
    }
}
