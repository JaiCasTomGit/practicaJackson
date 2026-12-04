package es.etg.jackson.ejercicios;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import es.etg.jackson.model.Todo;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class Ejercicio3Jackson {

    private static final String TODOS_URL =
            "https://jsonplaceholder.typicode.com/todos";

    private static final String HEADER_ACCEPT = "Accept";
    private static final String HEADER_ACCEPT_JSON = "application/json";

    private static final String MSG_TOTAL_TODOS = "Total de Todos: ";
    private static final String MSG_TODOS_PENDIENTES = "Todos pendientes: ";

    public static void main(String[] args) throws Exception {
        
        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(TODOS_URL))
                .header(HEADER_ACCEPT, HEADER_ACCEPT_JSON)
                .GET()
                .build();

        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );
        String jsonArray = response.body();

        
        List<Todo> todos = mapper.readValue(
                jsonArray,
                new TypeReference<List<Todo>>() {} 
        );

        System.out.println(MSG_TOTAL_TODOS + todos.size());
        long pendientes =
        todos.stream()
            .filter(t -> !t.isCompleted())
            .count();
        
        System.out.println(MSG_TODOS_PENDIENTES + pendientes);
    }
}
