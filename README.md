Parcial 2 - Backend de Gestión de Cines
¡Hola profe! Este es el registro de cambios y mejoras que implementé en el backend del proyecto. El objetivo principal fue migrar de una estructura básica a una arquitectura de capas robusta y aplicar tipado fuerte y mejores prácticas en la persistencia de datos.

1. 🏗️ Arquitectura de Capas (Refactorización de Estructura)
El cambio más crucial fue dividir el código en paquetes funcionales. Antes, todo estaba en el paquete raíz com.example.parcial2, lo cual dificultaba el mantenimiento y la escalabilidad.

La nueva estructura en capas es la siguiente:

Paquete Raíz (com.example.parcial2): Fue eliminado como contenedor de clases principales.

Nuevo paquete modelos: Contiene las Entidades JPA (Cine, Sala, etc.).

Nuevo paquete repositorios: Contiene las interfaces de Acceso a Datos (JpaRepository).

Nuevo paquete servicios: Contiene la Lógica de Negocio (donde se aplica la lógica y se llama a los Repositorios).

Nuevos paquetes modelos.dtos y modelos.mapas: Se utilizan para el Mapeo de Datos (CineDTO y el IMapaCine de MapStruct) para desacoplar la API de la capa de persistencia.

Nuevo paquete ayudas: Contiene clases o Enums auxiliares como tipoSala.

Esta reorganización garantiza que cada componente solo se encargue de una cosa (Principio de Responsabilidad Única).

2. 🛡️ Mejoras en Entidades JPA y Persistencia
Se corrigieron deficiencias en los modelos originales para asegurar la integridad de los datos en la base de datos (DB):

2.1. Tipado Fuerte para Tipos de Sala
Problema anterior: La sala tenía un campo String tipo susceptible a errores de tipeo.

Solución: Creé el enum tipoSala (en el paquete ayudas) con valores predefinidos (IMAX, VIP, DOLBY_ATMOS, etc.). En la entidad Sala, usé @Enumerated(EnumType.STRING) para forzar que solo se guarden estos valores en la DB.

2.2. Restricciones a Nivel de Columna
Se añadieron anotaciones @Column a todos los campos para imponer reglas de negocio:

Se utilizó nullable = false en campos obligatorios (ej. nombre, nit).

Se usó unique = true en campos que no deben repetirse (ej. nit del Cine).

Se definió length en los String para controlar el tamaño de la columna.

2.3. Anti-Bucles de Serialización (Jackson)
Para evitar que la serialización JSON cayera en bucles infinitos (Cine -> Salas -> Cine...), se implementaron las referencias:

        @JsonManagedReference en el lado "padre" (Cine.salas).

        @JsonBackReference en el lado "hijo" (Sala.cine).

3. ⚙️ Configuración y Dependencias Actualizadas
El archivo pom.xml se actualizó para soportar todas las nuevas funcionalidades:

APIs y Persistencia: Se agregaron los starters clave: spring-boot-starter-web (para REST) y spring-boot-starter-data-jpa (para Hibernate/JPA).

Base de Datos: Se cambió el conector de H2 a MySQL (mysql-connector-j), alineado con la configuración de propiedades.

Mapeo: Se incluyeron las dependencias de MapStruct (mapstruct y mapstruct-processor) para la gestión de DTOs.

4. 🔗 Conectividad a la Base de Datos
El archivo application.properties se configuró para apuntar a un entorno de desarrollo MySQL:

        spring.application.name=parcial2
        spring.datasource.url=jdbc:mysql://localhost/bd_cine
        spring.datasource.username=root
        spring.datasource.password=
        spring.jpa.hibernate.ddl-auto=create

Nota: El modo ddl-auto=create está activo. Esto es genial para desarrollo (recrea el esquema al iniciar), pero perderá todos los datos cada vez que se reinicie la aplicación.
