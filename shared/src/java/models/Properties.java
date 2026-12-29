package models;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonAutoDetect(
    getterVisibility = JsonAutoDetect.Visibility.NONE,
    isGetterVisibility = JsonAutoDetect.Visibility.NONE
)

public class Properties {
    @JsonProperty("gameVersion")
    private String gameVersion;

    @JsonProperty("apiKey")
    private String apiKey;

    @JsonProperty("lolPath")
    private String lolPath;

    private String LCUPort;
    private String LCUKey;

    public Properties(
        @JsonProperty("gameVersion") String gameVersion,
        @JsonProperty("apiKey") String apiKey,
        @JsonProperty("lolPath") String lolPath
    ){
        this.gameVersion = gameVersion;
        this.apiKey = apiKey;
        this.lolPath = lolPath;
        this.LCUPort = "";
        this.LCUKey = "";
    }

    public void setLCUPort(String port){
        this.LCUPort = port;
    }

    public void setLCUKey(String key){
        this.LCUKey = key;
    }

    /*
        GETTERS
    */

    public String getGameVersion(){
        return this.gameVersion;
    }

    public String getApiKey(){
        return this.apiKey;
    }

    public String getLolPath(){
        return this.lolPath;
    }

    public String getLCUPort(){
        return this.LCUPort;
    }

    public String getLCUKey(){
        return this.LCUKey;
    }

    public String toString(){
        return String.format("""
            Game version: %s
            """, this.gameVersion);
    }
}
