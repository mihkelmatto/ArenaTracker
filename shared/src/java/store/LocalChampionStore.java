package store;

import java.util.ArrayList;
import java.util.List;

import models.Champion;
import tools.jackson.core.type.TypeReference;
import utils.exceptions.ChampionNotFoundException;
import utils.JsonFileStorage;

public class LocalChampionStore implements ChampionStore{
    private final List<Champion> champions;
    private final JsonFileStorage fileStorage;

    public LocalChampionStore(){
        this.fileStorage = new JsonFileStorage();
        this.champions = this.fileStorage.load("championdata", new TypeReference<List<Champion>>(){});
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
    }
}
