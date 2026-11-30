import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.fasterxml.jackson.annotation.JsonValue;

public class APIQuery {

    public static void main(String[] args) throws IOException, InterruptedException {
        APIQuery query = new APIQuery("");
        //System.out.println(query.findAll());

        JsonValue parsed = Json.(query.findAll()); 

        System.out.print(parsed);
    }

    private String key;
    private final String BASE_URL = "https://api.nasa.gov/neo/rest/v1/feed?start_date=2015-09-07&end_date=2015-09-08&api_key=DEMO_KEY";
    private final HttpClient client;
    
    public APIQuery(String k) {
        client = HttpClient.newHttpClient();
    }

    public String findAll() throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                                .uri(URI.create(BASE_URL))
                                .GET()
                                .build();
        
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }
}
