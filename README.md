# Examen Final - Microservicios (Versión A)

## Integrantes
- Integrante 1: Edwin Camilo Garcia Garzon - 1152287
- Integrante 2: Omar Palencia - 1152270

## Versión del examen
**Versión A** — Sistema de Citas Médicas

## Estructura del proyecto
- `medicos/`: Microservicio de Médicos (puerto `8091`, base de datos H2 `medicos`)
- `citas/`: Microservicio de Citas (puerto `8092`, base de datos H2 `citas`)
- `compose.yaml`: Orquestación de ambos servicios con Docker Compose (`MEDICOS_URL=http://medicos:8091`)

## Ejecución con Docker
```bash
docker compose up --build
```
