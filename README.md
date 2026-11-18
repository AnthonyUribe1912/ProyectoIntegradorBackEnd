# Integrantes
Alisson Mediavilla
Jorge Rueda
Anthony Uribe

# Aventura en el Reino Perdido

Juego de rol interactivo por turnos desarrollado como proyecto integrador de Backend para la materia de Programación Backend en PUCETEC, Ecuador.

## Descripción

El jugador crea un personaje y explora distintas zonas de un reino fantástico. Durante la aventura se encuentra con enemigos, toma decisiones y participa en combates por turnos. El backend administra las reglas del juego y guarda el progreso del personaje para que pueda continuar la partida después.

## Objetivo

Desarrollar una API REST que permita gestionar personajes, exploración, combates, misiones e inventario, aplicando persistencia de datos y lógica de negocio en el servidor.

## Funcionalidades propuestas

- Crear y consultar personajes.
- Elegir una clase: guerrero, mago o arquero.
- Consultar estadísticas como vida, ataque, defensa, nivel y experiencia.
- Explorar zonas y generar encuentros con enemigos.
- Combatir por turnos con acciones como atacar, defenderse, usar una poción o escapar.
- Obtener experiencia y objetos al completar encuentros.
- Consultar el inventario y el progreso de las misiones.
- Guardar el avance de la partida en una base de datos.

## Alcance inicial (MVP)

La primera versión se enfocará en:

1. Crear un personaje y escoger una clase.
2. Explorar una zona: el bosque.
3. Enfrentarse a un conjunto pequeño de enemigos.
4. Resolver combates por turnos.
5. Guardar estadísticas e inventario del personaje.

## Ejemplo de interacción

```text
Jugador: Explorar el bosque
Servidor: ¡Apareció un lobo! Elige una acción: atacar, defenderse, usar poción o escapar.
Jugador: Atacar
Servidor: Causaste 12 puntos de daño. El lobo te causó 5 puntos de daño.
```

## Modelo de dominio propuesto

- **Usuario:** cuenta asociada al jugador.
- **Personaje:** nombre, clase, nivel, vida, ataque, defensa y experiencia.
- **Clase:** especialización y atributos iniciales del personaje.
- **Zona:** lugar explorable y encuentros disponibles.
- **Enemigo:** estadísticas, recompensas y comportamiento de combate.
- **Combate:** participantes, turno actual y estado de la batalla.
- **Objeto:** equipo o consumible que puede obtenerse o usarse.
- **Inventario:** objetos que posee el personaje.
- **Misión:** objetivo, progreso y recompensa.

## API propuesta

Rutas iniciales que se definirán y ajustarán durante el desarrollo:

| Método | Ruta | Descripción |
|---|---|---|
| `POST` | `/api/personajes` | Crear un personaje |
| `GET` | `/api/personajes/{id}` | Consultar personaje y estadísticas |
| `POST` | `/api/personajes/{id}/explorar` | Explorar una zona y generar un encuentro |
| `POST` | `/api/combates/{id}/acciones` | Ejecutar una acción del turno |
| `GET` | `/api/personajes/{id}/inventario` | Consultar el inventario |
| `GET` | `/api/personajes/{id}/misiones` | Consultar las misiones del personaje |

## Tecnologías previstas

- Java
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven

## Repositorio

[ProyectoIntegradorBackEnd en GitHub](https://github.com/AnthonyUribe1912/ProyectoIntegradorBackEnd.git)

## Estado del proyecto

Propuesta y alcance inicial. Las funcionalidades, rutas y tecnologías descritas son objetivos de diseño y pueden cambiar durante la implementación.
