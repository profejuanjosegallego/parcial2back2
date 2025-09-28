Parcial 2 - Backend de Gestión de Cines
¡Bienvenido al backend de la aplicación de gestión de cines!

Este proyecto ha pasado por una serie de refactorizaciones y mejoras clave para transformarse de un conjunto básico de clases de Spring Boot a un backend robusto, escalable y con una arquitectura clara.

A continuación, detallo los cambios principales que implementé en esta versión del proyecto.

1. Refactorización de la Estructura (Separación de Responsabilidades)
El cambio más importante fue la migración de la estructura original, donde todas las clases (Entidades JPA) estaban en el paquete raíz com.example.parcial2, a una estructura de capas clara.

Capa Antigua

Capa Nueva

Propósito

Paquete Raíz

modelos

Contiene las clases de las entidades JPA (Cine, Sala, DetalleCine).

N/A

repositorios

Interfaces para la persistencia de datos (extienden de JpaRepository).

N/A

servicios

Lógica de negocio pura (interactúa con los repositorios).

N/A

modelos.dtos

Objetos de Transferencia de Datos para desacoplar la API de las entidades.

N/A

modelos.mapas

Contiene MapStruct para mapear automáticamente entre DTOs y Entidades.

N/A

ayudas

Clases o Enums auxiliares.

Esta reorganización me permite escalar el proyecto fácilmente y mantiene cada componente enfocado en una sola tarea (Principio de Responsabilidad Única).

2. Mejoras y Correcciones de las Entidades JPA
Los modelos originales eran muy básicos y no incluían las anotaciones de configuración de columna correctas. Hice las siguientes correcciones en Cine, DetalleCine, y Sala:

2.1. Tipado Fuerte para Tipo de Sala
Antes: El campo tipo en la entidad Sala era un simple String (private String tipo;).

Corrección: Creé el enum tipoSala en el paquete ayudas con opciones como IMAX, VIP, DOLBY_ATMOS, etc. Luego, cambié el tipo de dato en Sala a private tipoSala tipo; y agregué la anotación @Enumerated(EnumType.STRING) para que se guarde correctamente como texto en la base de datos. Esto previene errores de tipeo y restringe los valores posibles.

2.2. Definición Estricta de Columnas
En todas las entidades (Cine, DetalleCine, Sala), agregué la anotación @Column para especificar los detalles de la tabla:

Se agregó la propiedad length (longitud máxima) para campos de texto como nombre, nit, direccion, etc.

Se agregó nullable = false a campos críticos para asegurar que estos datos son obligatorios.

Se agregó unique = true a campos que deben ser únicos, como nit en Cine, y la combinación direccion/telefono en DetalleCine.

2.3. Control de Referencias en JSON (Jackson)
Para evitar bucles infinitos al serializar las relaciones a JSON (ej. Cine tiene Salas, y cada Sala referencia el Cine), agregué las anotaciones de Jackson:

Cine.salas ahora usa @JsonManagedReference (el lado "padre").

Sala.cine ahora usa @JsonBackReference (el lado "hijo").

3. Configuración Avanzada de Dependencias (pom.xml)
El pom.xml inicial solo incluía el starter base y H2 para pruebas. Lo actualicé para construir una API completa:

API REST: Se agregó spring-boot-starter-web.

Persistencia: Se agregó spring-boot-starter-data-jpa para habilitar el uso de JpaRepository.

Base de Datos: Se eliminó la dependencia exclusiva de H2 y se incluyó el conector de MySQL (mysql-connector-j), alineado con la configuración de application.properties.

Mapeo: Se añadieron las dependencias de MapStruct (mapstruct y mapstruct-processor) para la conversión automatizada de DTOs.

4. Conectividad de Base de Datos (application.properties)
Finalmente, se configuró el proyecto para que se conecte a una base de datos real:

spring.application.name=parcial2
spring.datasource.url=jdbc:mysql://localhost/bd_cine
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=create

Motor: Se cambió a MySQL (bd_cine).

Desarrollo: La propiedad ddl-auto=create está activa, lo que significa que el esquema se creará (y se borrarán los datos previos) cada vez que inicie la aplicación, lo cual es ideal para el desarrollo rápido.
