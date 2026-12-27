package utils.apirequests;

public enum APIPaths {
    CHAMPIONS("http://ddragon.leagueoflegends.com/cdn/%s/data/en_US/champion.json"),
    VERSIONS("https://ddragon.leagueoflegends.com/api/versions.json"),
    // Positional args: game version, image-full (champion.image)
    IMAGES("https://ddragon.leagueoflegends.com/cdn/%s/img/champion/%s");

    private final String value;

    APIPaths(String value){
        this.value = value;
    }

    public String value(){
        return this.value;
    }
}
