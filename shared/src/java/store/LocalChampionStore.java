package store;

import java.util.ArrayList;
import java.util.List;

import models.Champion;
import models.Properties;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.JsonNode;
import utils.apirequests.APIClient;
import utils.exceptions.ChampionNotFoundException;
import utils.files.FilePaths;
import utils.files.FileStorage;
import utils.files.JsonFileStorage;

public class LocalChampionStore implements ChampionStore{
    private final JsonFileStorage jsonStorage;
    private final FileStorage fileStorage;
    private final APIClient apiclient;

    private Properties properties;
    private List<Champion> champions;
    private JsonNode keyUuidMap;

    public LocalChampionStore(){
        this.jsonStorage = new JsonFileStorage();
        this.fileStorage = new FileStorage();
        this.apiclient = new APIClient();

        this.properties = this.jsonStorage.load(FilePaths.PROPERTIES, Properties.class);
        this.champions = this.jsonStorage.load(FilePaths.CHAMPIONS, new TypeReference<List<Champion>>(){});
        this.keyUuidMap = this.jsonStorage.load(FilePaths.KEY_UUID, JsonNode.class);

        initProperties();
        initChampions();

        String latestArenaSeason = this.apiclient.getArenaSeasonUUID(
            this.properties.getLCUPort(), this.properties.getLCUKey()
        );

        if(!keyUuidMap.get("version").asString().equals(latestArenaSeason)){
            System.out.println("SEASON UUID OUTDATED");
        }
    }

    private void initProperties(){
        if(this.properties == null){
            System.out.println("Properties not found. Creating a new file. Please edit this to continue");
            this.properties = new Properties("", "", "");
            save(FilePaths.PROPERTIES);
            System.exit(-1);
        }

        if(this.properties.getLolPath().isBlank()){
            System.out.println("properties.json: missing lolPath");
            System.exit(-1);
        }

        String currentGameVersion = this.properties.getGameVersion();
        String latestGameVersion = apiclient.getGameVersion();

        if(!latestGameVersion.equals(currentGameVersion)){
            System.out.printf("GAME VERSION OUTDATED: (current: %s, latest: %s)\n", currentGameVersion, latestGameVersion);
            System.exit(-1);
            // TODO: handle versions
        }

        String[] lockfile = this.fileStorage.getLCUProperties(this.properties.getLolPath());
        this.properties.setLCUPort(lockfile[2]);
        this.properties.setLCUKey(lockfile[3]);
    }

    private void initChampions(){
        if(this.champions == null){
            System.out.println("Championdata not found. Creating new file.");
            
            this.champions = apiclient.getChampions(this.properties.getGameVersion());
            save(FilePaths.CHAMPIONS);
        }
        
        // TODO: get images in championCard.java?
        List<Champion> missingImages = fileStorage.getMissingImgList(this.champions);
        for(Champion c : missingImages){
            byte[] image = this.apiclient.getChampionImage(this.properties.getGameVersion(), c.getImage());
            this.fileStorage.saveImage(c.getImage(), image);
        }

        refreshFame();
    }

    public void refreshFame(){
        for(Champion c : this.champions){
            int key = c.getKey();
            String uuid = this.keyUuidMap.get(String.valueOf(key)).asString();

            int fame = this.apiclient.getFame(
                uuid,
                this.properties.getLCUPort(),
                this.properties.getLCUKey());

            c.setFame(fame);
        }
    }

    @Override
    public String setNickname(String name, String nickname) throws ChampionNotFoundException{
        Champion target = findChampion(name);
        if(target == null){
            throw new ChampionNotFoundException();
        }

        target.setNickname(nickname);
        save(FilePaths.CHAMPIONS);

        return target.getName();
    }

    @Override
    public String clearNickname(String name) throws ChampionNotFoundException{
        Champion target = findChampion(name);
        if(target == null){
            throw new ChampionNotFoundException();
        }

        target.clearNickname();
        save(FilePaths.CHAMPIONS);

        return target.getName();
    }

    @Override
    public void setFame(String name, int fame) throws ChampionNotFoundException{
        Champion target = findChampion(name);
        if(target == null){
            throw new ChampionNotFoundException();
        }

        target.setFame(fame);
        save(FilePaths.CHAMPIONS);
    }

    @Override
    public Champion findChampion(String name){
        for(Champion c : this.champions){
            if(name.equalsIgnoreCase(c.getName()) || name.equalsIgnoreCase(c.getNickname())){
                return c;
            }
        }
        
        return null;
    }

    @Override    
    public List<Champion> findChampions(String ... names){
        List<Champion> filtered = new ArrayList<>();

        for(String name : names){
            Champion champion = findChampion(name);

            if(champion != null){
                filtered.add(champion);
            }
        }
        
        return filtered;
    }

    @Override    
    public List<Champion> findChampions(int fame){
        List<Champion> filtered = new ArrayList<>();

        for(Champion c : this.champions){
            if(c.getFame() == fame){
                filtered.add(c);
            }
        }

        return filtered;
    }

    // this method exists because tests need to prevent saving
    protected void save(FilePaths file){
        switch(file){
            case PROPERTIES -> this.jsonStorage.save(file, this.properties);
            case CHAMPIONS -> this.jsonStorage.save(file, this.champions);
            default -> {}
        }
    }

    @Override    
    public List<Champion> getChampions(){
        return this.champions;
    }
}
