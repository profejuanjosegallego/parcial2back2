# 📽️ Cinema Nova - Backend Parcial

Sistema backend básico para la gestión de cines, sus detalles y salas del Cinema Nova.

## 📋 Descripción del Proyecto

Backend desarrollado para el parcial de Backend 2 que permite registrar y persistir información base de cines, implementando las capas esenciales de una aplicación Spring Boot.

## 🎯 Requerimientos Implementados

✅ Dependencias Maven completadas  
✅ 3 entidades JPA implementadas (Cine, DetalleCine, Sala)  
✅ 2 repositorios con consultas personalizadas  
✅ 1 DTO + Mapper para transferencia de datos  
✅ 1 servicio con operación de guardado

## 🏗️ Estructura del Proyecto

- src/main/java/
- ├── ayudas/          # Utilidades y manejo de errores
- │   ├── MensajeError.java
- │   └── Tipos.java
- ├── dtos/            # Data Transfer Objects
- │   └── CineDTO.java
- ├── mapper/          # Conversión entidad-DTO
- │   └── IMapaCine.java
- ├── modelos/         # Entidades JPA
- │   ├── Cine.java
- │   ├── DetalleCine.java
- │   └── Sala.java
- ├── repositorios/    # Capa de acceso a datos
- │   ├── ICineRepositorio.java
- │   └── ISalaRepositorio.java
- └── servicios/       # Lógica de negocio
- └── CineServicio.java

## 🔧 Tecnologías Utilizadas

- **Spring Boot** - Framework principal
- **Spring Data JPA** - Persistencia de datos
- **MapStruct** - Mapeo entidad-DTO
- **Maven** - Gestión de dependencias
- **Base de datos** - (H2/MySQL según configuración)

## 📦 Entidades Principales

### Cine
Representa el cine principal con información básica y sus relaciones.

### DetalleCine
Contiene información detallada del cine (dirección, capacidad, servicios, etc.).

### Sala
Define las salas individuales con sus características específicas.

## 🚀 Funcionalidades

El servicio implementa la operación de **guardar**:

- `CineServicio.guardar()` - Persiste un nuevo cine con su información completa

Los repositorios incluyen:
- `ICineRepositorio` - CRUD de cines + 1 consulta personalizada
- `ISalaRepositorio` - CRUD de salas + 1 consulta personalizada

## 📝 Notas de Desarrollo

- Las entidades incluyen validaciones básicas JPA
- El mapper `IMapaCine` facilita la conversión entre `Cine` y `CineDTO`
- La clase `MensajeError` estandariza el manejo de errores
- `Tipos.java` contiene enumerados para constantes del sistema

---

**Desarrollado para:** Parcial Backend 2 - Cinema Nova  
**Fecha:** 2025-10-01
