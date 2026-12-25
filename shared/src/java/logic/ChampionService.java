package logic;

import java.util.List;

import models.Champion;
import store.ChampionStore;
import store.LocalChampionStore;
import utils.exceptions.ArenaException;
import utils.exceptions.ChampionNotFoundException;

/*
    Intermediary between the user interface and championstore (database or equivalent)
    does validation that isn't specific to GUI, CLI or championstore type (no parsing, type validation, existence checks, etc.)

    This class shouldn't directly edit Champion objects.
*/

public class ChampionService {
    private ChampionStore championstore;

    public ChampionService(){
        this.championstore = new LocalChampionStore();
    }

    public ChampionService(ChampionStore championstore) {
        this.championstore = championstore;
    }  

    public String setNickname(String name, String nickname) throws ArenaException{
        if(nickname.isBlank()){
            throw new ArenaException("Nickname can't be blank");
        }
        if(championstore.findChampion(nickname) != null){
            throw new ArenaException("Nickname already exists");
        }

        return this.championstore.setNickname(name, nickname);
    }

    public String clearNickname(String name) throws ArenaException{
        return this.championstore.clearNickname(name);
    }

    public void setFame(String name, int fame) throws ArenaException{
        if(fame < 0 || fame > 3){
            throw new ArenaException("Fame must be between 0-3");
        }

        this.championstore.setFame(name, fame);
    }

    public Champion findChampion(String name) throws ArenaException{
        Champion champion = this.championstore.findChampion(name);
        if(champion == null){
            throw new ChampionNotFoundException();
        }
        
        return champion;
    }

    public List<Champion> findChampions(String ... names){
        return this.championstore.findChampions(names);
    }

    public List<Champion> findChampions(int fame) throws ArenaException{
        if(fame < 0 || fame > 3){
            throw new ArenaException("Fame must be between 0-3");
        }
        
        return this.championstore.findChampions(fame);
    }

    public List<Champion> getChampions(){
        return this.championstore.getChampions();
    }
}
