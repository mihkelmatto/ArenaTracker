package utils.apirequests;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import models.Champion;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ArrayNode;

public class APIClient {
    private final APIRequests requests;
    private final ObjectMapper mapper;

    public APIClient(){
        this.requests = new APIRequests();
        this.mapper = new ObjectMapper();
    }

    private JsonNode toJson(String value){
        return mapper.readValue(value, JsonNode.class);
    }

    public String getGameVersion(){
        String response = requests.get(APIPaths.VERSIONS.value());

        if(response == null){
            return null;
        }

        JsonNode node = toJson(response);
        return node.asArray().get(0).asString();

    }
    
    public List<Champion> getChampions(String gameVersion){
        String response = requests.get(
            String.format(APIPaths.CHAMPIONS.value(), gameVersion)
        );

        if(response == null){
            return null;
        }

        JsonNode node = toJson(response).get("data");

        List<Champion> championsList = new ArrayList<>();

        for(String nameProperty : node.propertyNames()){
            JsonNode championData = node.get(nameProperty);

            String id = championData.get("id").asString();
            int key = championData.get("key").asInt();
            String name = championData.get("name").asString();
            String image = championData.get("image").get("full").asString();

            championsList.add(new Champion(id, key, image, name, name, 0, 0));
        }

        return championsList;
    }

    public byte[] getChampionImage(String gameVersion, String imageFull){
        byte[] response = requests.getImage(
            String.format(APIPaths.IMAGES.value(), gameVersion, imageFull)
        );

        if(response == null){
            return new byte[0];
        }

        return response;
    }

    public String getArenaSeasonUUID(String port, String auth){
        String response = requests.getLcu(
            String.format(APIPaths.LCU_CHERRYLOBBY_ACTIVESEASON.value(), port),
            auth
        );

        if(response == null){
            return null;
        }

        JsonNode node = toJson(response);
        
        return node.asArray()
        .get(0)
        .get("ChampionsCompletedTrack")
        .get("Id")
        .asString();
    }

    public int getFame(String championUUID, String port, String auth){
        String response = requests.getLcu(
            String.format(
                APIPaths.LCU_CAP_MISSIONS.value(),
                port,
                URLEncoder.encode(
                    String.format("[\"%s\"]", championUUID),
                    StandardCharsets.UTF_8)
                ), 
            auth
        );

        if(response == null){
            return -1;
        }

        ArrayNode tiers = toJson(response)
            .get("series")
            .asArray()
            .get(0)
            .get("missions")
            .asArray();

        int counter = 0;
        for(JsonNode tier : tiers){
            String status = tier.get("status").asString();
            if(status.equals("COMPLETED")){
                counter++;
            }
        }

        return counter;
    }
}
