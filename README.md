# Laboratorio: API REST de Estudiantes con Spring Boot

Este proyecto consiste en una API REST desarrollada con **Spring Boot**, **Java 21** y **Gradle**. Su objetivo es mostrar información de estudiantes mediante diferentes endpoints y una interfaz web sencilla para visualizar los datos.

---

## Requisitos

Antes de ejecutar el proyecto, asegúrate de tener instalado:

- Java JDK 21 o superior

Puedes verificar la versión con el siguiente comando:

```bash
java -version
```

---

## Ejecución del proyecto

El proyecto utiliza el **Gradle Wrapper**, por lo que no es necesario instalar Gradle.

### Windows

```powershell
.\gradlew.bat bootRun
```

### Linux / macOS

```bash
chmod +x gradlew
./gradlew bootRun
```

Una vez iniciado, la aplicación estará disponible en:

```
http://localhost:8080
```

---

## Endpoints

### Página principal

**URL:**

```
http://localhost:8080/
```

Muestra una interfaz web donde se visualiza la información de los estudiantes.

### Obtener un estudiante

**Método:** `GET`

**URL:**

```
http://localhost:8080/api/estudiante
```

**Respuesta de ejemplo:**

```json
{
  "id": 1,
  "nombre": "Juan Pérez",
  "carrera": "Ingeniería de Software",
  "semestre": 5
}
```

### Obtener todos los estudiantes

**Método:** `GET`

**URL:**

```
http://localhost:8080/api/estudiantes
```

Devuelve una lista de estudiantes en formato JSON.

---

## Estructura del proyecto

```text
Nueva carpeta/
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── DemoApplication.java
│   │   │   ├── Estudiante.java
│   │   │   └── EstudianteController.java
│   │   └── resources/
│   │       ├── static/
│   │       │   └── index.html
│   │       └── application.properties
├── preguntas_reflexion.md
├── build.gradle
└── README.md
```

---

## Limpiar la compilación

Si deseas eliminar los archivos generados durante la compilación, ejecuta:

### Windows

```powershell
.\gradlew.bat clean
```

### Linux / macOS

```bash
./gradlew clean
```
