import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import models.Champion;
import store.ChampionStore;
import store.LocalChampionStore;
import utils.files.FilePaths;


public class TestChampionService {
    private ChampionStore store;
    private List<Champion> champions;
    private Champion champion1;
    private Champion champion2;

    @BeforeEach
    void setup(){
        this.store = new LocalChampionStore(){             
            @Override
            protected void save(FilePaths file){
                return;
            }
        };

        this.champions = store.getChampions();
        this.champion1 = new Champion("test1", 0);
        this.champion2 = new Champion("test2", 3);

        this.champions.clear();
        this.champions.add(this.champion1);
        this.champions.add(this.champion2);
    }

    // TODO: find champion by name, alias

    @Test
    void findChampionsListByName(){
        this.champions.add(new Champion("test3", 3));
        this.champions.add(new Champion("test4", 1));
        this.champions.add(new Champion("test5", 2));

        ArrayList<Champion> targetChampions = new ArrayList<>();
        targetChampions.add(this.champion1);
        targetChampions.add(this.champion2);

        String[] targetNames = new String[targetChampions.size()];
        for(int i = 0; i<targetChampions.size(); i++){
            targetNames[i] = targetChampions.get(i).getName();
        }

        List<Champion> result = this.store.findChampions(targetNames);

        assertEquals(targetNames.length, result.size());
        assertTrue(result.containsAll(targetChampions));
    }

    @Test
    void findChampionsListByFame(){
        ArrayList<Champion> targetChampions = new ArrayList<>();
        int targetFame = 1;

        targetChampions.add(new Champion("test3", targetFame));
        targetChampions.add(new Champion("test4", targetFame));
        targetChampions.add(new Champion("test5", targetFame));

        this.champions.addAll(targetChampions);
        List<Champion> result = this.store.findChampions(targetFame);

        assertNotEquals(targetChampions.size(), this.champions.size());
        assertEquals(targetChampions.size(), result.size());
        assertTrue(result.containsAll(targetChampions));
    }
}