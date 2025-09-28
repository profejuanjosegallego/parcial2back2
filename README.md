## Datos de entrega
- Estudiante: Daniel Esteban Quintero Caro
- Rama: feat/solution-Daniel_Quintero


# Parcial 2 — Backend (Cine)

Este repositorio contiene la solución del parcial usando **Spring Boot 3.5**, **Java 17** y **H2**.

## Cómo ejecutar
```bash
./mvnw spring-boot:run        # (Windows PowerShell/CMD: mvnw.cmd spring-boot:run)
# H2 console: http://localhost:8080/h2-console
# JDBC URL: jdbc:h2:mem:parcial2db;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
# user: sa / password: (vacío)
```

## Estructura relevante
```
src/main/java/com/example/parcial2/
  Cine.java
  DetalleCine.java
  Sala.java
  repository/
    CineRepository.java
    DetalleCineRepository.java
    SalaRepository.java
  dto/
    CineDTO.java
  mapper/
    CineMapper.java
  service/
    CineService.java
    DetalleCineService.java
    SalaService.java
```

## Mapeo de requisitos
- **(i) Completar dependencias** → `pom.xml` con `spring-boot-starter-data-jpa`, `spring-boot-starter-validation`, `h2` y `spring-boot-starter-test`.
- **(ii) Completar 3 entidades con relaciones** → `Cine`, `DetalleCine` (dueño del `@OneToOne`), `Sala` (`@ManyToOne` → `Cine`), usando `jakarta.persistence.*`.
- **(iii) 3 repositorios con 1 consulta personalizada c/u** →
  - `CineRepository.findByCiudadIgnoreCase(...)` (JOIN con `DetalleCine` por ciudad).
  - `DetalleCineRepository.findByCineNit(...)` (por NIT del cine).
  - `SalaRepository.findByTipoAndCapacidadMin(...)` (por tipo y capacidad mínima).
- **(iv) 1 DTO + 1 mapper** → `CineDTO` y `CineMapper` (manual).
- **(v) 3 servicios que guardan** → `CineService.save(...)`, `DetalleCineService.save(...)`, `SalaService.save(...)`.
- **(vi) No se exige controlador** → no se crean endpoints.

## Notas
- Entidades mantienen bidireccionalidad mínima (`Cine#setDetalle`, `Sala#setCine`).
- El proyecto levanta con H2 en memoria y crea las tablas automáticamente (`ddl-auto=update`).
