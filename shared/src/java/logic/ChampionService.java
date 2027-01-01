package logic;

import java.util.Comparator;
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
    private final ChampionStore championstore;

    public ChampionService(){
        this.championstore = new LocalChampionStore();
    }

    public ChampionService(ChampionStore championstore){
        this.championstore = championstore;
    }

    public boolean refreshFame(){
        if(!championstore.readLockFile()){
            return false;
        }
        
        return championstore.refreshFame();
    }

    public int getTotalFame(){
        List<Champion> champions = championstore.getChampions();
        int counter = 0;

        for(Champion c : champions){
            counter += c.getFame();
        }

        return counter;
    }

    public int getFame3Count(){
        List<Champion> champions = championstore.getChampions();
        int counter = 0;

        for(Champion c : champions){
            int fame = c.getFame();
            if(fame == 3){
                counter++;
            }
        }

        return counter;
    }

    public String setNickname(String name, String nickname) throws ArenaException{
        if(nickname.isBlank()){
            throw new ArenaException("Nickname can't be blank");
        }
        if(championstore.findChampion(nickname) != null){
            throw new ArenaException("Nickname already exists");
        }

        return championstore.setNickname(name, nickname);
    }

    public String clearNickname(String name) throws ArenaException{
        return championstore.clearNickname(name);
    }

    public Champion findChampion(String name) throws ArenaException{
        Champion champion = championstore.findChampion(name);
        if(champion == null){
            throw new ChampionNotFoundException();
        }
        
        return champion;
    }

    public List<Champion> findChampions(String ... names){
        return championstore.findChampions(names);
    }

    public List<Champion> findChampions(int fame) throws ArenaException{
        if(fame < 0 || fame > 3){
            throw new ArenaException("Fame must be between 0-3");
        }
        
        return championstore.findChampions(fame);
    }

    public List<Champion> getChampions(){
        return championstore.getChampions();
    }

    public Comparator<Champion> getComparator(String by){
        Comparator<Champion> comparator = switch(by.toLowerCase()){
            case "name" -> Comparator.comparing(Champion::getName, String.CASE_INSENSITIVE_ORDER);
            case "fame" -> Comparator.comparingInt(Champion::getFame).reversed();
            case "games" -> Comparator.comparingInt(Champion::getGames).reversed();
            default -> Comparator.comparing(Champion::getName, String.CASE_INSENSITIVE_ORDER);
        };
        return comparator;
    }
}
