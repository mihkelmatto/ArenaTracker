package store;

import java.util.ArrayList;
import java.util.List;

import models.Champion;
import models.Properties;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.JsonNode;
import utils.apirequests.APIClient;
import utils.files.FilePaths;
import utils.files.FileStorage;
import utils.files.JsonFileStorage;

public class LocalChampionStore implements ChampionStore{
    private final JsonFileStorage jsonStorage;
    private final FileStorage fileStorage;
    private final APIClient apiclient;

    private final Properties properties;
    private final List<Champion> champions;
    private final JsonNode keyUuidMap;
    private final JsonNode aliasNameMap;

    public LocalChampionStore(){
        this.jsonStorage = new JsonFileStorage();
        this.fileStorage = new FileStorage();
        this.apiclient = new APIClient();

        this.properties = jsonStorage.load(FilePaths.PROPERTIES, Properties.class);
        this.champions = jsonStorage.load(FilePaths.CHAMPIONS, new TypeReference<List<Champion>>(){});
        this.keyUuidMap = jsonStorage.load(FilePaths.KEY_UUID, JsonNode.class);
        this.aliasNameMap = jsonStorage.load(FilePaths.ALIAS_NAME, JsonNode.class);

        initProperties();
        initChampions();
        refreshFame();
    }

    // TODO: check lockfile before refresh
    @Override
    public boolean readLockFile(){
        String[] lockfile = fileStorage.getLCUProperties(properties.getLolPath());

        if(lockfile == null){
            return false;
        }

        properties.setLCUPort(lockfile[2]);
        properties.setLCUKey(lockfile[3]);

        String latestArenaSeason = apiclient.getArenaSeasonUUID(
            properties.getLCUPort(), properties.getLCUKey()
        );

        if(!keyUuidMap.get("version").asString().equals(latestArenaSeason)){
            System.out.println("SEASON UUID OUTDATED");
        }

        return true;
    }

    private void initProperties(){
        if(properties == null){
            System.out.println("Properties not found. Creating a new file. Please edit this to continue");
            jsonStorage.save(FilePaths.PROPERTIES, new Properties("", "", ""));
            System.exit(-1);
        }

        if(properties.getLolPath().isBlank()){
            System.out.println("properties.json: missing lolPath");
            System.exit(-1);
        }

        String currentGameVersion = properties.getGameVersion();
        String latestGameVersion = apiclient.getGameVersion();

        if(!latestGameVersion.equals(currentGameVersion)){
            System.out.printf("GAME VERSION OUTDATED: (current: %s, latest: %s)\n", currentGameVersion, latestGameVersion);
            System.exit(-1);
            // TODO: handle versions
        }

        readLockFile();
    }

    private void initChampions(){
        if(champions == null){
            System.out.println("Championdata not found. Creating new file.");
            jsonStorage.save(FilePaths.CHAMPIONS, apiclient.getChampions(properties.getGameVersion()));
        }
        
        // TODO: get images in championCard.java?
        List<Champion> missingImages = fileStorage.getMissingImgList(champions);
        for(Champion c : missingImages){
            byte[] image = apiclient.getChampionImage(properties.getGameVersion(), c.getImage());
            fileStorage.saveImage(c.getImage(), image);
        }
    }

    @Override
    public boolean refreshFame(){
        String LCUPort = properties.getLCUPort();
        String LCUKey = properties.getLCUKey();

        if(LCUPort == null || LCUKey == null){
            System.out.println("Refreshfame failed: missing lockfile values");
            return false;
        }

        System.out.println("Refreshing fame data");

        for(Champion c : champions){
            int championKey = c.getKey();
            String uuid = keyUuidMap.get(String.valueOf(championKey)).asString();

            int fame = apiclient.getFame(uuid, LCUPort, LCUKey);
            c.setFame(fame);
        }
        
        System.out.println("Fame data refreshed");
        save(FilePaths.CHAMPIONS);
        return true;
    }

    @Override
    public Champion findChampion(String name){
        JsonNode aliasname = aliasNameMap.get(name);
        String query = (aliasname == null) ? name : aliasname.toString().replace("\"", "");
        System.out.println("Searching champion: " + query);

        for(Champion c : champions){
            if(query.equalsIgnoreCase(c.getName())){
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

        for(Champion c : champions){
            if(c.getFame() == fame){
                filtered.add(c);
            }
        }

        return filtered;
    }

    public int getTotalFame(){
        int counter = 0;

        for(Champion c : champions){
            counter += c.getFame();
        }

        return counter;
    }

    public int getFame3Count(){
        int counter = 0;

        for(Champion c : champions){
            int fame = c.getFame();
            if(fame == 3){
                counter++;
            }
        }

        return counter;
    }

    // this method exists because tests need to prevent saving
    protected void save(FilePaths file){
        switch(file){
            case PROPERTIES -> jsonStorage.save(file, properties);
            case CHAMPIONS -> jsonStorage.save(file, champions);
            default -> {}
        }
    }

    @Override    
    public List<Champion> getChampions(){
        return champions;
    }
}
