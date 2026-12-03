package es.etg.jackson.ejercicios;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import es.etg.jackson.model.User;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Ejercicio1Jackson {

    private static final String USERS_URL =
            "https://jsonplaceholder.typicode.com/users/1";

    private static final String HEADER_ACCEPT = "Accept";
    private static final String HEADER_ACCEPT_JSON = "application/json";

    private static final String MSG_NOMBRE = "Nombre del usuario: ";
    private static final String MSG_EMAIL = "Email del usuario: ";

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
        String json = response.body();


        User user = mapper.readValue(json, User.class);

        System.out.println(MSG_NOMBRE + user.getName());
        System.out.println(MSG_EMAIL + user.getEmail());
    }
}
