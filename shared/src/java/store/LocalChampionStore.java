package store;

import java.util.ArrayList;
import java.util.List;

import models.Champion;
import models.Properties;
import tools.jackson.core.type.TypeReference;
import utils.apirequests.APIClient;
import utils.exceptions.ChampionNotFoundException;
import utils.files.FileStorage;
import utils.files.JsonFileStorage;

public class LocalChampionStore implements ChampionStore{
    private final JsonFileStorage fileStorage;
    private final APIClient apiclient;

    private Properties properties;
    private List<Champion> champions;

    public LocalChampionStore(){
        this.fileStorage = new JsonFileStorage();
        this.apiclient = new APIClient();

        String gameLatestVersion = apiclient.getGameLatestVersion();

        this.properties = this.fileStorage.load("properties", Properties.class); 
        if(properties == null){
            System.out.println("Properties not found. Creating new file.");
            this.properties = new Properties(gameLatestVersion);
            save();
        }
        if(!gameLatestVersion.equals(this.properties.getGameVersion())){
            System.out.printf("GAME VERSION OUTDATED: (current: %s, latest: %s)\n", this.properties.getGameVersion(), gameLatestVersion);
            // TODO: handle versions
        }

        
        this.champions = this.fileStorage.load("championdata", new TypeReference<List<Champion>>(){});
        if(this.champions == null){
            System.out.println("Championdata not found. Creating new file.");
            
            this.champions = apiclient.getChampions(this.properties.getGameVersion());
            save();
        }

        FileStorage.downloadImages(this.champions, apiclient, this.properties.getGameVersion());
    }

    @Override
    public String setNickname(String name, String nickname) throws ChampionNotFoundException{
        Champion target = findChampion(name);
        if(target == null){
            throw new ChampionNotFoundException();
        }

        target.setNickname(nickname);
        this.save();

        return target.getName();
    }

    @Override
    public String clearNickname(String name) throws ChampionNotFoundException{
        Champion target = findChampion(name);
        if(target == null){
            throw new ChampionNotFoundException();
        }

        target.clearNickname();
        this.save();

        return target.getName();
    }

    @Override
    public void setFame(String name, int fame) throws ChampionNotFoundException{
        Champion target = findChampion(name);
        if(target == null){
            throw new ChampionNotFoundException();
        }

        target.setFame(fame);
        this.save();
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

    @Override    
    public List<Champion> getChampions(){
        return this.champions;
    }

    protected void save(){
        this.fileStorage.save("championdata", this.champions);
        this.fileStorage.save("properties", this.properties);
    }
}
