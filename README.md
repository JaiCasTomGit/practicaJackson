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

*MODIFICAR - Se reutiliza la POJO User, Deserialización de colecciones (TypeReference): Explicar que al apuntar al endpoint /users (que devuelve un array JSON en lugar de un objeto único), se utiliza new TypeReference<List<User>>() {} en el readValue para evitar el borrado de tipos (type erasure) de Java y asegurar que Jackson cree una lista de instancias User en lugar de mapas genéricos (LinkedHashMap), volvemos a usar DeserializationFeature en false para evitar errores, se muestra el total de usuarios recuperados para imprimir los datos de cada usuario usando sus getters.*
