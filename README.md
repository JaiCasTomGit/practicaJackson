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

