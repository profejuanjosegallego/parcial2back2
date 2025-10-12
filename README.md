# Solución parcial2back2 - Cinema Nova

Proyecto listo para ejecutar con controladores REST, servicios, repositorios y H2.

## Ejecutar

1. Descomprime el proyecto y entra en la carpeta:
```bash
unzip solucionparcial2back2.zip -d solucionparcial2back2
cd solucionparcial2back2
```

2. Construir y ejecutar:
```bash
mvn clean package
mvn spring-boot:run
```

3. Endpoints disponibles:
- `POST /api/cines` — crear cine (body: Cine JSON)
- `GET /api/cines` — listar cines
- `GET /api/cines/{id}` — obtener cine por id

- `POST /api/detalle-cines` — crear detalle de cine
- `GET /api/detalle-cines` — listar detalles
- `GET /api/detalle-cines/{id}` — obtener detalle por id

- `POST /api/salas` — crear sala
- `GET /api/salas` — listar salas
- `GET /api/salas/{id}` — obtener sala por id

4. H2 console:
Visita `http://localhost:8080/h2-console` con URL `jdbc:h2:mem:parcialdb`.

## Pull Request

1. Crea una rama nueva, copia los archivos del proyecto y sube:
```bash
git checkout -b feat/solucion-andreamarind
git add .
git commit -m "Solución: controladores REST y configuraciones"
git push origin feat/solucion-andreamarind
```

2. Abre el Pull Request en GitHub comparando `feat/solucion-andreamarind` con la rama base (por ejemplo `main`).

