# Jackson

## Hecho por Jaime Castro Tomás 2º DAW

## Ejercicio 1 - Obtener un usuario

- Se ha creado una clase `User` con los campos necesarios para identificar un usuario (`id`, `name`, `username` y `email`). También se ha hecho el metodo `toString()` por buenas prácticas y mejor legibilidad.

- Se crea la clase `Ejercicio1Jackson`, donde se realiza la petición `GET` al *endpoint* `/users/1`, deserializa la respuesta a un objeto `User` llama a los getters de `name` y `email` para mostrar ambos datos por consola.

- En la clase `Ejercicio1Jackson` se añade la línea `DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false` esto permitirá que los campos que no estén vistos en `User` no lancen un error al deserializar la respuesta.

Se realiza una prueba y da los siguientes resultados: 
```bash
Nombre del usuario: Leanne Graham
Email del usuario: Sincere@april.biz
```

## Ejercicio 2 - Listar todos los usuarios

- Se reutiliza la POJO `User` del ejercicio anterior, ya que al apuntar al endpoint `/users` la API devuelve un array JSON de ese mismo modelo en lugar de un único objeto.

- Se crea la clase `Ejercicio2Jackson` dentro de la ruta `.../src/main/java/es/etg/jackson/ejercicios` en ella se realizan las siguientes configuraciones: 

    - Se usa `new TypeReference<List<User>>() {}` en `readValue` para evitar el borrado de tipos de Java y que Jackson cree una lista de instancias `User` en lugar de un mapa genérico como `LinkedHashMap`.

    - Para evitar errores se vuelve a usar `DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES` en `false`.

    - Se muestra el total de los usuarios recuperados con el uso de los getter configurados para imprimir los datos de cada usuario.

## Ejercicio 3 - Filtrar tareas

- Se crea un nuevo POJO (`Todo`), se encuentra empaquetada en `model`, tiene los atributos de un `Todo` (`userId`, `id`, `title` y `completed`) junto a sus getter/setter y un método toString().

- En `Ejercicio3Jackson` se apunta al endpoint `/todos` y se usa `new TypeReference<List<Todo>>` para convertir el array JSON en una colección tipada y manteniendo el uso de `DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES` en `false`

- Para saber que `Todos` no están completados se hace uso de `.filter` que analice las entradas con su getter `isCompleted()` declarando un parámetro `t` que cuando este sea `false` descarta aquellas que estén en `true` y las cuenta con `.count()`. Devolverá un `long` con las tareas pendientes.

```bash
Total de Todos: 200
Todos pendientes: 110
```