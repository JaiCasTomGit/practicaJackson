package es.etg.jackson.ejercicios;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import es.etg.jackson.model.User;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class Ejercicio2Jackson {

    private static final String USERS_URL =
            "https://jsonplaceholder.typicode.com/users";

    private static final String HEADER_ACCEPT = "Accept";
    private static final String HEADER_ACCEPT_JSON = "application/json";

    private static final String MSG_TOTAL_USERS = "Total de usuarios: ";

    public static void main(String[] args) throws Exception {
        
        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(USERS_URL))
                .header(HEADER_ACCEPT, HEADER_ACCEPT_JSON)
                .GET()
                .build();

        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );
        String jsonArray = response.body();

        
        List<User> users = mapper.readValue(
                jsonArray,
                new TypeReference<List<User>>() {} 
        );

        System.out.println(MSG_TOTAL_USERS + users.size());
        users.stream()
                .forEach(p -> System.out.println("ID: "+ p.getId() + " - Nombre: " + p.getName()));
    }
}
