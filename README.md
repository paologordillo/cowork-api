# Cowork API - Sistema de Reservas de Sala

## 📋 Control de Entregables Obligatorios

* **Código Fuente:** El código fuente completo se encuentra alojado en este repositorio público de GitHub.
* **URL del Repositorio:** [https://github.com/paologordillo/cowork-api](https://github.com/paologordillo/cowork-api)

---

## 👤 Datos del Alumno y Curso

* **Curso:** Desarrollo Backend Java Spring Boot
* **Alumno:** Paolo Gordillo
* **Institución:** Tecsup

---

## 🚀 Cómo Ejecutar el Proyecto (Comando Exacto)

Para compilar las dependencias en memoria y levantar el servidor local de la aplicación, ejecute el siguiente comando exacto desde la raíz del proyecto en su terminal:

```bash
./mvnw spring-boot:run
```

---

# Responsabilidad de cada Capa

**Controller:** Actúa como el punto de entrada de la API para las peticiones HTTP externas; se encarga de mapear las rutas, recibir los cuerpos JSON, procesar los parámetros de consulta (@RequestParam), cabeceras (@RequestHeader) y archivos (MultipartFile), delegando inmediatamente el flujo al servicio sin interactuar jamás con el repositorio.

**Service:** Centraliza y encapsula el 100% de las reglas de negocio y lógica de la aplicación (tales como la asignación de estados iniciales por defecto, validaciones de estados permitidos mediante excepciones y la eliminación manual en cascada de colecciones), coordinando las llamadas de persistencia y transformación de datos.

**Repository:** Simula la capa de persistencia gestionando el almacenamiento de datos puramente en memoria volátil a través de colecciones estáticas (List<>), administrando de forma segura y concurrente la asignación de identificadores únicos mediante contadores AtomicLong.

**DTO (Records de Java):** Estructuras de datos completamente inmutables que transportan la información de forma segura entre el cliente externo y la API, aislando las entidades de dominio y utilizando anotaciones de formato de Jackson (@JsonFormat) para estandarizar las respuestas JSON de cara al cliente.

**Mapper:** Componente utilitario que expone métodos estáticos dedicados exclusivamente a la conversión de datos bidireccional entre objetos de modelo puro (Entities) y objetos de transferencia de datos (DTOs), encargándose además de procesar y concatenar campos calculados dinámicamente.

---

# 📌 Listado de todos los Endpoints (Método y Ruta)

## 🏢 Recursos de Salas (/api/salas)

* GET /api/salas - Retorna la lista completa de todas las salas registradas (Cód. HTTP: 200 OK).

* GET /api/salas/{id} - Obtiene el detalle de una sala específica mediante su ID numérico (Cód. HTTP: 200 OK).

* POST /api/salas - Registra una nueva sala en el sistema, omitiendo el estado 'activa' para inicializarlo por defecto en true (Cód. HTTP: 201 Created).

* PUT /api/salas/{id} - Actualiza los campos de una sala existente identificada por su ID (Cód. HTTP: 200 OK).

* DELETE /api/salas/{id} - Remueve una sala del sistema y ejecuta de manera automática una limpieza en cascada manual de todas sus reservas asociadas (Cód. HTTP: 204 No Content).

* GET /api/salas/info - Endpoint complementario que provee los metadatos globales del sistema, versión y autoría de la API (Cód. HTTP: 200 OK).

---

## 📅 Recursos de Reservas (/api/reservas)

* POST /api/reservas - Crea una nueva reserva vinculada a una sala, forzando de manera estricta el estado inicial a "PENDIENTE" y ocultando contraseñas internas (Cód. HTTP: 201 Created).

* GET /api/reservas/{id} - Obtiene los datos detallados de una reserva específica a través de su ID en formato JSON formateado (Cód. HTTP: 200 OK).

* GET /api/reservas - Recupera la lista de reservas permitiendo aplicar filtros dinámicos opcionales combinados por intersección (?estado=...&fecha=...&salaId=...) (Cód. HTTP: 200 OK).

* GET /api/reservas/sala/{salaId} - Lista de forma directa y exclusiva todas las reservas registradas que pertenecen a una sala específica (Cód. HTTP: 200 OK).

* PUT /api/reservas/{id}/estado - Modifica el estado actual de la reserva recibiendo el parámetro obligado ?nuevoEstado=..., restringiendo la entrada únicamente a valores válidos (Cód. HTTP: 200 OK).

* DELETE /api/reservas/{id} - Elimina permanentemente del registro en memoria una reserva por su ID (Cód. HTTP: 204 No Content).

* POST /api/reservas/{id}/comprobante - Permite la carga de archivos binarios tipo PDF mediante peticiones Multipart, requiriendo además la cabecera personalizada X-Cliente-Id (Cód. HTTP: 200 OK).
