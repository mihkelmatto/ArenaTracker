package utils.exceptions;

public class ChampionNotFoundException extends ArenaException{
    public ChampionNotFoundException(){
        super("Champion not found");
    }
}
