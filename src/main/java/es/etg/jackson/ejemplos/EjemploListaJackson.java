package es.etg.jackson.ejemplos;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import es.etg.jackson.model.Post;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class EjemploListaJackson {

    private static final String POSTS_URL =
            "https://jsonplaceholder.typicode.com/posts";

    private static final String HEADER_ACCEPT = "Accept";
    private static final String HEADER_ACCEPT_JSON = "application/json";

    private static final String MSG_TOTAL_POSTS = "Total de posts: ";
    private static final int LIMITE_TITULOS = 3;

    public static void main(String[] args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(POSTS_URL))
                .header(HEADER_ACCEPT, HEADER_ACCEPT_JSON)
                .GET()
                .build();

        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );
        String jsonArray = response.body();

        // Deserialización correcta a List<Post>
        List<Post> posts = mapper.readValue(
                jsonArray,
                new TypeReference<List<Post>>() {} // La clase anónima captura el tipo genérico
        );

        System.out.println(MSG_TOTAL_POSTS + posts.size());
        // Mostrar los títulos de los primeros posts
        posts.stream()
                .limit(LIMITE_TITULOS)
                .forEach(p -> System.out.println(p.getTitle()));
    }
}