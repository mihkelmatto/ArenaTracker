package models;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonAutoDetect(
    getterVisibility = JsonAutoDetect.Visibility.NONE,
    isGetterVisibility = JsonAutoDetect.Visibility.NONE
)

public class Properties {
    @JsonProperty
    private String gameVersion;

    public Properties(
        @JsonProperty("gameVersion") String gameVersion
    ){
        this.gameVersion = gameVersion;
    }

    public String getGameVersion(){
        return this.gameVersion;
    }

    public String toString(){
        return String.format("""
            Game version: %s
            """, this.gameVersion);
    }
}
