package utils.apirequests;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.cert.CertificateFactory;
import java.util.Base64;

import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;

class APIRequests {
    private final HttpClient client;
    private final HttpClient lcuClient;

    public APIRequests(){
        this.client = HttpClient.newHttpClient();
        this.lcuClient = createLcuClient();
    }

    private static HttpClient createLcuClient(){
        try (InputStream pem = APIRequests.class.getResourceAsStream("/riotgames.pem")) {
            if (pem == null) {
                throw new IllegalStateException("resources/riotgames.pem not found");
            }

            KeyStore trustStore = KeyStore.getInstance(KeyStore.getDefaultType());
            trustStore.load(null, null);
            trustStore.setCertificateEntry(
                "riot-games",
                CertificateFactory.getInstance("X.509").generateCertificate(pem)
            );

            TrustManagerFactory trustManagers =
                TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagers.init(trustStore);

            SSLContext sslContext = SSLContext.getInstance("TLS");
            sslContext.init(null, trustManagers.getTrustManagers(), null);

            return HttpClient.newBuilder()
                .sslContext(sslContext)
                .build();
        } catch (IOException | GeneralSecurityException e) {
            throw new IllegalStateException("LCU client creation failed", e);
        }
    }

    public byte[] getImage(String uri){
        return get(uri, "image/*", HttpResponse.BodyHandlers.ofByteArray(), null, this.client); 
    }

    public String get(String uri){
        return get(uri, "application/json", HttpResponse.BodyHandlers.ofString(), null, this.client);
    }

    public String getLcu(String uri, String auth){
        auth = "Basic " + Base64.getEncoder().encodeToString(("riot:" + auth).getBytes(StandardCharsets.UTF_8));
        return get(uri, "application/json", HttpResponse.BodyHandlers.ofString(), auth, this.lcuClient);
    }

    private <T> T get(String uri, String accept, HttpResponse.BodyHandler<T> bodyHandler, String auth, HttpClient client){
        try{
            HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(URI.create(uri))
                .header("Accept", accept);

            if(auth != null){
                builder.header("Authorization", auth);
                builder.header("rejectUnauthorized", "true");
            }

            HttpRequest request = builder.GET().build();
            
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
            System.out.printf("GET %s failed: %s\n", uri, e);
            return null;
        }
        catch(InterruptedException e){
            Thread.currentThread().interrupt();
            System.out.printf("GET %s interrupted (%s)%s\n", uri, e);
            return null;
        }
    }
}
