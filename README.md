# Suite de Pruebas con JUnit 5, Mockito y JaCoCo - Gestión de Tareas

Este proyecto implementa una suite de pruebas automatizadas sobre una aplicación Spring Boot de gestión de tareas, aplicando JUnit 5 y Mockito para pruebas unitarias, `@WebMvcTest` para la capa de controladores, `@DataJpaTest` para la capa de repositorios, y JaCoCo para medir la cobertura de código.

---

## 🛠️ Configuración y Requisitos

- **Java:** Versión 17 o superior (el proyecto está configurado con Java 21).
- **Spring Boot:** Versión 3.2.5.
- **Base de Datos para Pruebas:** H2 Database (en memoria), configurada automáticamente mediante `@DataJpaTest`.
- **Motor de Construcción:** Maven 3.9.x o superior (se incluye wrapper `./mvnw`).

---

## 🚀 Ejecución de Pruebas y Cobertura

Para limpiar el proyecto, ejecutar todas las pruebas y verificar que se cumpla el umbral de cobertura (mínimo 70% de líneas), ejecute el siguiente comando en la raíz del proyecto:

```bash
./mvnw clean test jacoco:check
```

- **Reporte HTML:** El reporte detallado de cobertura se genera en `target/site/jacoco/index.html`.
- **Umbral de Cobertura:** Se configuró la regla `jacoco:check` con un mínimo del **70%** de cobertura en líneas para el código de la aplicación.

---

## 🧪 Descripción de las Clases de Prueba

### 1. `TareaServiceTest` (Pruebas Unitarias - Mockito)
Ubicación: `src/test/java/com/ejemplo/test/service/TareaServiceTest.java`

Esta clase evalúa la lógica de negocio de `TareaService` en aislamiento. Utiliza la extensión de Mockito (`MockitoExtension`) para simular el comportamiento del repositorio de datos sin realizar llamadas reales a la base de datos.
- **Casos de prueba:**
  - `crear_conTituloValido_guardaYRetorna`: Valida que una tarea con un título válido sea guardada correctamente en el repositorio.
  - `crear_conTituloVacio_lanzaIllegalArgumentException`: Verifica que se lance una excepción si se intenta crear una tarea con título vacío o en blanco, y asegura que el repositorio nunca sea llamado.
  - `buscarPorId_noExiste_lanzaEntityNotFoundException`: Comprueba que se lance una excepción `EntityNotFoundException` cuando la tarea buscada no existe en la base de datos.
  - `buscarPorId_existe_retornaTarea`: Valida que se obtenga correctamente la tarea correspondiente al ID solicitado.
  - `completar_existe_marcaComoCompletadaYRetorna`: Comprueba que una tarea existente pueda marcarse como completada y guardarse correctamente con dicho estado.

### 2. `TareaControllerTest` (Pruebas de Integración Web - `@WebMvcTest`)
Ubicación: `src/test/java/com/ejemplo/test/controller/TareaControllerTest.java`

Esta clase evalúa el comportamiento de los endpoints expuestos en `TareaController` de manera aislada usando un entorno Mock MVC. Se inyecta un mock del servicio usando `@MockBean` para verificar la respuesta HTTP y el formato del JSON devuelto.
- **Casos de prueba:**
  - `get_tareaExiste_retorna200`: Realiza una petición GET a `/api/tareas/1` y verifica que se retorne un código de estado `200 OK` con los datos en formato JSON.
  - `get_noExiste_retorna404`: Realiza una petición GET a `/api/tareas/99` y comprueba que se retorne un estado `404 Not Found` cuando el servicio lanza una excepción.
  - `crear_conTituloValido_retorna201`: Envía una petición POST a `/api/tareas` para crear una tarea y verifica que retorne `201 Created` y los campos esperados.
  - `completar_existe_retorna200`: Envía una petición PUT a `/api/tareas/1/completar` y comprueba que la tarea sea modificada exitosamente devolviendo un código `200 OK`.

### 3. `TareaRepositoryTest` (Pruebas de Persistencia - `@DataJpaTest`)
Ubicación: `src/test/java/com/ejemplo/test/repository/TareaRepositoryTest.java`

Esta clase evalúa la capa de persistencia (`TareaRepository`) utilizando una base de datos H2 en memoria. Utiliza `TestEntityManager` para persistir entidades de prueba de forma controlada y comprobar que las consultas personalizadas de Spring Data JPA funcionen de manera correcta.
- **Casos de prueba:**
  - `findByCompletada_false_retornaUnaTarea`: Persiste una tarea con estado no completada (`completada = false`) y comprueba que el método personalizado `findByCompletada(false)` la recupere con éxito filtrando por dicho atributo.

---

## 📊 Evidencia de Cobertura JaCoCo

El reporte generado por JaCoCo confirma una cobertura de código del **95%** en el bundle general y **100%** de cobertura en la capa de servicios (`TareaService`), superando exitosamente el umbral mínimo del 70% configurado en el `pom.xml`.

A continuación se muestra la captura de pantalla del reporte obtenido:

![Reporte JaCoCo](jacoco_report.png)
