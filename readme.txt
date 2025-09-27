🎬 Proyecto Parcial 2 – Gestión de Cines con Spring Boot

Este proyecto implementa un sistema básico de gestión de Cines, sus Detalles y las Salas, utilizando Spring Boot, JPA e Hibernate con base de datos MySQL.

📌 Dependencias añadidas

En el archivo pom.xml se agregaron las siguientes dependencias esenciales:

Spring Web: para exponer endpoints REST y manejar JSON.
Spring Data JPA: para el manejo de entidades y persistencia con Hibernate.
MySQL Driver: para la conexión con la base de datos MySQL.
H2 Database: base de datos en memoria para pruebas.
MapStruct: librería para facilitar el mapeo entre Entidades y DTOs.
📌 Entidades

Se definieron tres entidades principales con relaciones y anotaciones JPA:

Cine

Relación @OneToOne con DetalleCine.
Relación @OneToMany con Sala.
Uso de @JsonManagedReference para controlar la serialización JSON.

DetalleCine

Relación @OneToOne con Cine.
Uso de @JsonBackReference para evitar recursión infinita.

Sala

Relación @ManyToOne con Cine.
Uso de @JsonBackReference.

👉 Además, se agregaron anotaciones como @Column para mayor control de restricciones (nullable, unique).

📌 Repositorios

Se crearon 3 repositorios (@Repository), uno por cada entidad, extendiendo de JpaRepository:

CineRepository
DetalleCineRepository
SalaRepository

Cada repositorio incluye al menos una consulta personalizada con @Query.

📌 DTO y Mapper

Se creó un DTO para la entidad Cine con el fin de exponer datos sin enviar toda la estructura completa.

CineDTO
CineMapper (implementación con MapStruct)

Esto permite convertir fácilmente entre Entidades y DTOs.

📌 Servicios

Se implementaron 3 servicios (@Service), uno por cada entidad:

CineService
DetalleCineService
SalaService

Cada servicio incluye una operación básica de guardar (save) en la base de datos.

📌 Serialización JSON

Para evitar problemas de recursión infinita al exponer relaciones bidireccionales, se añadieron las anotaciones de Jackson:

@JsonManagedReference (lado padre)
@JsonBackReference (lado hijo)

Ejemplo en Cine:

@OneToOne(mappedBy = "cine")
@JsonManagedReference(value = "cine-detalle")
private DetalleCine detalle;

Ejemplo en DetalleCine:

@OneToOne
@JoinColumn(name = "cine_id", nullable = false, unique = true)
@JsonBackReference(value = "cine-detalle")
private Cine cine;
