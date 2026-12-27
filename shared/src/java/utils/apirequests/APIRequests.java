package utils.apirequests;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

class APIRequests {
    private HttpClient client;

    public APIRequests(){
        this.client = HttpClient.newHttpClient();
    }

    public byte[] getImage(String uri){
        return get(uri, "image/*", HttpResponse.BodyHandlers.ofByteArray()); 
    }

    public String get(String uri){
        return get(uri, "application/json", HttpResponse.BodyHandlers.ofString());
    }

    private <T> T get(String uri, String accept, HttpResponse.BodyHandler<T> bodyHandler){
        try{
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(uri))
                .header("Accept", accept)
                .GET().build();
            
            System.out.printf("Sending get request: %s\n", request.toString());
            HttpResponse<T> response = client.send(request, bodyHandler);
    
            int status = response.statusCode();
    
            if(status < 200 || status >= 300){
                throw new IOException(String.format("GET %s failed with HTTP %s\n", uri, status));
            }
            
            System.out.printf("Get request successful: %s\n", request.toString());
            return response.body();
        }
        catch(IOException e){
            System.out.printf("GET %s failed (%s)%s\n", uri, e);
            return null;
        }
        catch(InterruptedException e){
            Thread.currentThread().interrupt();
            System.out.printf("GET %s interrupted (%s)%s\n", uri, e);
            return null;
        }
    }
}
