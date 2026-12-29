import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import logic.ChampionService;
import models.Champion;
import store.LocalChampionStore;
import utils.exceptions.ArenaException;
import utils.files.FilePaths;


public class TestChampionService {
    private ChampionService service;
    private List<Champion> champions;
    private Champion champion1;
    private Champion champion2;

    @BeforeEach
    void setup(){
        this.service = new ChampionService(
            new LocalChampionStore(){              
                @Override
                protected void save(FilePaths file){
                    return;
                }
            }
        );

        this.champions = this.service.getChampions();
        this.champion1 = new Champion("test1", 0);
        this.champion2 = new Champion("test2", 3);

        this.champions.clear();
        this.champions.add(this.champion1);
        this.champions.add(this.champion2);
    }

    @Test
    void setNickname() throws ArenaException{
        String targetName = this.champion1.getName();
        String newName = "new";

        this.service.setNickname(targetName, newName);

        assertEquals(champion1, this.service.findChampion(newName));
        assertEquals(champion1.getNickname(), newName);
    }

    @Test
    void nicknameHasToBeUnique(){
        String targetName = this.champion1.getName();

        String[] testNames = {
            this.champion2.getNickname(),
            this.champion2.getName()
        };

        for(String name : testNames){
            assertThrows(ArenaException.class,  () -> {
                this.service.setNickname(targetName, name);
            });
        }
    }

    @Test
    void nicknameCantBeBlank(){
        String[] testNames = {"", " ", "\n", " \n "};

        for(String name : testNames){
            assertThrows(ArenaException.class,  () -> {
                this.service.setNickname(this.champion1.getName(), name);
            });
        }
    }

    @Test
    void clearNickname() throws ArenaException{
        String originalNickname = this.champion1.getNickname();
        String newNickname = "new";
        assertNotEquals(originalNickname, newNickname);

        this.service.setNickname(originalNickname, newNickname);
        assertEquals(this.champion1.getNickname(), newNickname);

        this.service.clearNickname(originalNickname);
        assertEquals(this.champion1.getName(), originalNickname);
    }

    @Test
    void setFame() throws ArenaException{
        int newFame = 2;
        assertNotEquals(champion1.getFame(), newFame);

        this.service.setFame(this.champion1.getName(), newFame);
        assertEquals(champion1.getFame(), newFame);
    }

    @Test
    void setInvalidFame(){
        String targetName = this.champion1.getName();
        int initialValue = this.champion1.getFame();
        int[] testValues = {-1, 4};
        
        for(int n : testValues){
            assertThrows(ArenaException.class, () -> {
                this.service.setFame(targetName, n);
            });
        }

        assertEquals(initialValue, this.champion1.getFame());
    }

    @Test
    void findChampionByName() throws ArenaException{
        Champion target = this.champion1;
        assertEquals(target, this.service.findChampion(target.getName()));
    }

    @Test
    void findChampionByNickname() throws ArenaException{
        Champion target = this.champion1;
        String nickname = "new";

        this.service.setNickname(target.getName(), nickname);
        assertEquals(target, this.service.findChampion(nickname));
    }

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

        List<Champion> result = this.service.findChampions(targetNames);

        assertEquals(targetNames.length, result.size());
        assertTrue(result.containsAll(targetChampions));
    }

    @Test
    void findChampionsListByFame() throws ArenaException{
        ArrayList<Champion> targetChampions = new ArrayList<>();
        int targetFame = 1;

        targetChampions.add(new Champion("test3", targetFame));
        targetChampions.add(new Champion("test4", targetFame));
        targetChampions.add(new Champion("test5", targetFame));

        this.champions.addAll(targetChampions);
        List<Champion> result = this.service.findChampions(targetFame);

        assertNotEquals(targetChampions.size(), this.champions.size());
        assertEquals(targetChampions.size(), result.size());
        assertTrue(result.containsAll(targetChampions));
    }
}