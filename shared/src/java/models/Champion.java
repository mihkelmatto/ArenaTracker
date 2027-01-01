package models;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/*
    ### Name
    rules:
    - isn't blank
    - is unique

    ### Fame
    rules:
    - Range: 0-3

*/

@JsonAutoDetect(
    getterVisibility = JsonAutoDetect.Visibility.NONE,
    isGetterVisibility = JsonAutoDetect.Visibility.NONE
)

public class Champion implements Comparable<Champion>{
    @JsonProperty("id")
    private final String id;

    @JsonProperty("key")
    private final int key;

    @JsonProperty("image")
    private final String image;

    @JsonProperty("name")
    private final String name;
    
    @JsonProperty("fame")
    private int fame;

    @JsonProperty("games")
    private int games;

    public Champion(String name, int fame){
        this("", -1, "", name, fame, 0);
    }

    @JsonCreator
    public Champion(
        @JsonProperty("id") String id,
        @JsonProperty("key") int key,
        @JsonProperty("image") String image,
        @JsonProperty("name") String name,
        @JsonProperty("fame") int fame,
        @JsonProperty("games") int games
    ){  
        this.id = id;
        this.key = key;
        this.image = image;
        this.name = name;
        this.fame = fame;
        this.games = games;
    }

    /*
        names asc -> levels desc
    */
   
    @Override
    public int compareTo(Champion to){
        int result = name.compareToIgnoreCase(to.name);
        
        if(result == 0){
            result = Integer.compare(to.fame, this.fame);
        }

        return result;
    }

    @Override
    public String toString(){
        return String.format("%s | %-16s", this.fame, name);
    }

    /*
        Setters
    */

    public void setFame(int fame){
        this.fame = fame;
    }

    /*
        Getters
    */

    public String getId(){
        return id;
    }

    public int getKey(){
        return key;
    }

    public String getImage(){
        return image;
    }

    public String getName(){
        return name;
    }

    public int getFame(){
        return this.fame;
    }

    public int getGames(){
        return this.games;
    }
}