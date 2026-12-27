package utils.apirequests;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import models.Champion;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ArrayNode;

public class APIClient {
    private final APIRequests requests;
    private final ObjectMapper mapper;
    public static void main(String[] args) {
        APIClient client = new APIClient();
        System.out.println(Arrays.toString(client.getChampionImage("16.24.1", "Akali.png")));
    }

    public APIClient(){
        this.requests = new APIRequests();
        this.mapper = new ObjectMapper();
    }

    private JsonNode toJson(String value){
        return mapper.readValue(value, JsonNode.class);
    }

    public List<Champion> getChampions(String gameVersion){
        String response = requests.get(
            String.format(APIPaths.CHAMPIONS.value(), gameVersion)
        );

        if(response == null){
            return new ArrayList<>();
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

    public String getGameLatestVersion(){
        String response = this.requests.get(APIPaths.VERSIONS.value());

        if(response == null){
            return "";
        }

        ArrayNode node = toJson(response).asArray();
        return node.get(0).asString();
    }

    public byte[] getChampionImage(String gameVersion, String imageFull){
        byte[] response = this.requests.getImage(
            String.format(APIPaths.IMAGES.value(), gameVersion, imageFull)
        );

        if(response == null){
            return new byte[0];
        }

        return response;
    }
}
