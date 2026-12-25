package store;

import java.util.List;
import models.Champion;
import utils.exceptions.ChampionNotFoundException;

/*
    Loads, stores, saves, edits champion data.
    Assumes requests are already validated against business logic (so the store shouldn't be directly interacted with)
    Only does existence checks where necessary
*/

public interface ChampionStore {
    public String setNickname(String name, String nickname) throws ChampionNotFoundException;

    public String clearNickname(String name) throws ChampionNotFoundException;

    public void setFame(String name, int fame) throws ChampionNotFoundException;

    public Champion findChampion(String name);
    
    public List<Champion> findChampions(String ... names);
    
    public List<Champion> findChampions(int fame);
    
    public List<Champion> getChampions();
}
