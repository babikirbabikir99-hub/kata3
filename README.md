# Kata 3 · Cliente HTTP y JSON

Cliente Java que consulta un catálogo de libros por HTTP, convierte la
respuesta a objetos Java y guarda un resumen en JSON con Gson.

## Entorno y ejecución

Java 21, Maven y Gson 2.13.2. Compila desde la raíz con `mvn package`.
En la terminal de IntelliJ, ejecuta `java ServidorDemo.java`.
Después ejecuta `Main.java` con el botón Run.

`Main` acepta dos argumentos opcionales, la URL y el fichero de salida.
Por defecto usa `http://127.0.0.1:8083/books` y `resumen.json`.

## Clases principales

- `BookClient` envía el GET, comprueba el estado y deserializa la respuesta.
- `Book` representa cada libro recibido.
- `CatalogSummary` selecciona los títulos y cuenta los libros.
- `Main` coordina la consulta y guarda el resultado en UTF-8.
- `ServidorDemo` devuelve respuestas conocidas para verificar el cliente.

## Contrato y verificación

`GET /books` devuelve una lista JSON de objetos con `title` y `year`.
Con los libros del servidor de pruebas, el primer resultado es:

```json
{"titles":["El jardín","Órbitas","La torre"],"total":3}
```

- `/books/no-existe` devuelve HTTP 404.
- `/books/invalido` devuelve HTTP 200 con un cuerpo JSON inválido.
- Con el servidor parado, el cliente muestra un fallo de conexión.

## Repeticiones

- Día 1. Implementé la consulta HTTP, la conversión a objetos y la salida JSON.
- Día 2. Filtré los libros publicados desde 2020, incluido. Verifiqué que
  `resumen.json` contiene «Órbitas» y «La torre», con un total de 2 libros.
- Día 3. Ordené los títulos tras aplicar el filtro por año. Comprobé que
  «La torre» aparece antes que «Órbitas» y que el total sigue siendo 2.

## Vídeo explicativo

[Ver la defensa de la Kata 3](https://youtu.be/bzJRrmwa06c)