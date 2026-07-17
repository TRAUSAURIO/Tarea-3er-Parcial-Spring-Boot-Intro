# Preguntas de Reflexión - Laboratorio Spring Boot

A continuación se presentan las respuestas a las preguntas de reflexión planteadas en la práctica del laboratorio.

---

## 1. ¿Qué función cumple `@RestController`?

`@RestController` sirve para indicar que una clase será un controlador REST. Gracias a esta anotación, Spring Boot recibe las peticiones HTTP y devuelve directamente la información al cliente, normalmente en formato JSON, sin necesidad de crear una página HTML.

---

## 2. ¿Qué diferencia existe entre devolver texto plano y devolver JSON?

La diferencia es que el **texto plano** solo envía un mensaje simple, como una cadena de texto, mientras que **JSON** organiza la información en una estructura con claves y valores. Esto hace que sea mucho más fácil para aplicaciones, páginas web o móviles leer y utilizar los datos.

---

## 3. ¿Qué hace `@GetMapping`?

`@GetMapping` se utiliza para crear un endpoint que responde a las peticiones **GET**. Normalmente se usa cuando queremos consultar o mostrar información sin modificar los datos del servidor.

---

## 4. ¿Qué función cumple `@RequestParam`?

`@RequestParam` permite recibir datos que vienen en la URL, por ejemplo:

```text
http://localhost:8080/estudiante?id=1
```

Con esta anotación podemos obtener ese valor dentro del método y usarlo para hacer búsquedas o filtros.

---

## 5. ¿Por qué Spring Boot se usa principalmente en el backend?

Spring Boot se utiliza principalmente en el backend porque ahí es donde se procesa toda la lógica del sistema. Con él podemos conectarnos a bases de datos, manejar usuarios, validar información y crear APIs para que otras aplicaciones puedan acceder a los datos. La parte visual normalmente se desarrolla con HTML, CSS y JavaScript.

---

## 6. ¿Qué información debería devolver una API REST?

Una API REST debería devolver los datos solicitados, normalmente en formato JSON. También debe enviar un código de estado HTTP para indicar si la petición fue correcta o si ocurrió algún error, además de algunas cabeceras con información sobre la respuesta.

---

## 7. ¿Qué diferencia hay entre frontend y backend en este laboratorio?

En este laboratorio, el **backend** es la aplicación hecha con Spring Boot, donde creamos los endpoints y la lógica para devolver la información de los estudiantes.

El **frontend** fue la herramienta que usamos para probar esos endpoints, como la terminal con `curl` o `Invoke-RestMethod`, ya que desde ahí enviábamos las solicitudes y veíamos las respuestas que devolvía el backend.
