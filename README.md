# Sistema de Batalla RPG - Ejercicio 4

**Universidad del Valle de Guatemala**  
**CC2008 - Introducción a la Programación Orientada a Objetos**  
**Estudiante:** Alejandro Sagastume  

##  Descripción del Proyecto

Sistema de batalla por turnos desarrollado en Java que implementa herencia, polimorfismo y el patrón MVC para crear un juego de rol simplificado.

## Competencias Desarrolladas

-  Diseño con diagrama UML de clases
-  Implementación con herencia y polimorfismo
-  Aplicación del patrón MVC
-  Separación de responsabilidades
-  Encapsulación y buenas prácticas

##  Arquitectura del Sistema

### Jerarquía de Clases
### Patrón MVC
- **Modelo:** Clases de negocio (Combatiente, Item, etc.)
- **Vista:** BatallaView (entrada de usuario)
- **Controlador:** BatallaController (lógica de batalla)
- **Main:** Coordina el flujo general

##  Funcionalidades

- **Sistema de Roles:** Guerrero (tanque) vs Explorador (versátil)
- **Enemigos Dinámicos:** 1-3 enemigos aleatorios por batalla
- **Versiones Jefe:** 30% probabilidad, stats aumentados + habilidad extra
- **Sistema de Items:** Cantidades limitadas, efectos variados
- **Combate por Turnos:** IA simple para enemigos
- **Registro de Acciones:** Últimas 3 acciones mostradas

##  Cómo Ejecutar

```bash
# Compilar
javac *.java

# Ejecutar
java Main
