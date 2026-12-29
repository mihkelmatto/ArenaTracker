package utils.apirequests;

public enum APIPaths {
    // response: all data about champions
    CHAMPIONS(Urls.DDRAGON + "/cdn/%s/data/en_US/champion.json"),
    
    // response: versions as str[]
    VERSIONS(Urls.DDRAGON + "/api/versions.json"),

    // args: game version, image-full (champion.image)
    // response: image file (read as byte[])
    IMAGES(Urls.DDRAGON + "/cdn/%s/img/champion/%s"),

    // args: username, tagline, apikey
    // response: {puuid, gameName, tagLine}
    ACCOUNT_RIOTID(Urls.RIOTEUROPE + "/riot/account/v1/accounts/by-riot-id/%s/%s?api_key=%s"),

    // args: puuid, apikey
    // response: {puuid, gameName, tagLine}
    ACCOUNT_PUUID(Urls.RIOTEUROPE + "/riot/account/v1/accounts/by-puuid/%s?api_key=%s"),

    // args: port (lockfile), champion UUID list ["UUID_1", "UUID_2"]
    LCU_CAP_MISSIONS(Urls.LCU + ":%s/lol-cap-missions/v1/getmissions?Ids=%s"),

    // args: port (lockfile)
    // response: data about the latest arena season (used to get arena season uuid)
    LCU_CHERRYLOBBY_ACTIVESEASON(Urls.LCU + ":%s/lol-game-data/assets/v1/cherry-lobby.json");

    private static class Urls{
        private static final String DDRAGON = "http://ddragon.leagueoflegends.com";
        private static final String RIOTEUROPE = "https://europe.api.riotgames.com";
        private static final String RIOTEUW = "https://euw1.api.riotgames.com";
        private static final String LCU = "https://127.0.0.1";
    }

    private final String value;

    APIPaths(String value){
        this.value = value;
    }

    public String value(){
        return this.value;
    }

}
