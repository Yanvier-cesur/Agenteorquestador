# Asistente de Alumnos (Hibernate + LangChain4j)

Proyecto en Java (Maven) que combina persistencia con **Hibernate/H2** y enrutamiento de intenciones mediante **LangChain4j** (compatible con Ollama y Groq).

## Estructura del proyecto

- `ejercicio-1`: Capa de datos con Hibernate (`Alumno` 1:N `Nota`), `AlumnoRepository`, `AlumnoService` y carga inicial de 4 alumnos sin duplicados.
- `ejercicio-2`: Bucle de chat por consola con `ModelFactory` (permite cambiar entre Ollama y Groq modificando una línea).
- `ejercicio-3`: `OrquestadorService` que detecta la intención del usuario en formato JSON (`buscar_alumno`, `listar_alumnos` o `fuera_de_dominio`) y ejecuta la consulta contra la base de datos.

## Requisitos

- Java 17+
- Maven
- **Ollama** en local (`http://localhost:11434`, modelo `llama3.1`) **o** una API Key de **Groq** (`GROQ_API_KEY`).

## Cómo ejecutar

1. Clona el repositorio y recarga las dependencias de Maven (`pom.xml`).
2. En `AI/ModelFactory.java`, elige el proveedor descomentando `crearOllama()` o `crearGroq()`.
    - Si usas **Groq**, define la variable de entorno `GROQ_API_KEY` con tu clave.
    - Si usas **Ollama**, asegúrate de tenerlo ejecutándose con el modelo descargado (`ollama run llama3.1`).
3. Ejecuta la clase `Main`.

## Ejemplos de uso

- `dame los datos de Ana` → Muestra los datos y notas de Ana.
- `muéstrame todos` → Lista todos los alumnos con sus notas.
- `¿qué hora es?` → Responde que solo se atienden consultas sobre alumnos.
- `salir` → Cierra la aplicación.