package models;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/*
    ### Name
    rules:
    - isn't blank
    - is unique


    ### Nickname
    Nickname is used as a substitute of name for  method args

    Nickname rules:
    - isn't blank
    - is unique
    - can't be equal to a champion's name
    
    These also apply to the target champion:
    - Ahri -> Ahri: exception (already in use)
    - setNickname(name, name) should also throw an exception (use clearNickname instead)


    ### Fame
    rules:
    - Range: 0-3
*/

@JsonAutoDetect(
    getterVisibility = JsonAutoDetect.Visibility.NONE,
    isGetterVisibility = JsonAutoDetect.Visibility.NONE
)

public class Champion implements Comparable<Champion>{
    @JsonProperty("name")
    private String name;

    @JsonProperty("nickname")
    private String nickname;
    
    @JsonProperty("fame")
    private int fame;

    public Champion(String name, int fame){
        this(name, name, fame);
    }

    @JsonCreator
    public Champion(
        @JsonProperty("name") String name,
        @JsonProperty("nickname") String nickname,
        @JsonProperty("fame") int fame
    ){
        this.name = name;
        this.nickname = nickname;
        this.fame = fame;
    }

    /*
        Levels desc -> names asc
    */
   
    @Override
    public int compareTo(Champion to){
        int result = Integer.compare(to.fame, this.fame);
        
        if(result == 0){
            result = this.name.compareToIgnoreCase(to.name);
        }

        return result;
    }

    @Override
    public String toString(){
        return String.format("%s | %-16s| nick: %-16s", this.fame, this.name, this.nickname);
    }

    /*
        Setters
    */

    public void setNickname(String nick){
        this.nickname = nick;
    }

    public void clearNickname(){
        this.nickname = this.name;
    }

    public void setFame(int fame){
        this.fame = fame;
    }

    /*
        Getters
    */
    
    public String getName(){
        return this.name;
    }

    public String getNickname(){
        return this.nickname;
    }

    public int getFame(){
        return this.fame;
    }
}