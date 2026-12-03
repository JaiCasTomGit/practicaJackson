package es.etg.jackson.ejemplos;

import com.fasterxml.jackson.databind.ObjectMapper;

import es.etg.jackson.model.Post;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class EjemploBasicoJackson {

    private static final String POSTS_URL =
            "https://jsonplaceholder.typicode.com/posts/1";

    private static final String HEADER_ACCEPT = "Accept";
    private static final String HEADER_ACCEPT_JSON = "application/json";

    private static final String MSG_POST_OBTENIDO = "Post obtenido: ";
    private static final String MSG_TITULO = "Título: ";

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
        String json = response.body();


        Post post = mapper.readValue(json, Post.class);

        System.out.println(MSG_POST_OBTENIDO + post);
        System.out.println(MSG_TITULO + post.getTitle());
    }
}
