package store;

import java.util.List;
import models.Champion;

/*
    Loads, stores, saves, edits champion data.
    Assumes requests are already validated against business logic (so the store shouldn't be directly interacted with)
    Only does existence checks where necessary
*/

public interface ChampionStore {
    public boolean readLockFile();

    public boolean refreshFame();

    public Champion findChampion(String name);

    public List<Champion> findChampions(String ... names);
    
    public List<Champion> findChampions(int fame);

    public int getTotalFame();

    public int getFame3Count();
    
    public List<Champion> getChampions();
}
