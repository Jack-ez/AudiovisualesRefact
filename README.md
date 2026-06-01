Gestión de Contenidos Audiovisuales
Descripción
Este proyecto fue desarrollado para la asignatura de Programación Orientada a Objetos (POO). El sistema permite gestionar diferentes tipos de contenidos audiovisuales utilizando conceptos fundamentales de orientación a objetos, persistencia de datos, principios SOLID, arquitectura MVC y pruebas unitarias.
Los contenidos gestionados por el sistema son:
* Películas
* Series de TV
* Documentales
Además, se manejan las siguientes entidades relacionadas:
* Actores
* Temporadas
* Investigadores

Características Implementadas

Etapa 1: Manejo de Archivos

Se implementó persistencia de datos mediante archivos CSV.

Lectura de archivos

* peliculas.csv
* actores.csv
* series.csv
* temporadas.csv
* documentales.csv
* investigadores.csv

Escritura de archivos

Se implementaron métodos para almacenar información en archivos CSV:

* guardarPeliculas()
* guardarSeries()
* guardarDocumentales()

Etapa 2: Refactorización y Código Limpio

Se realizaron mejoras en la estructura del código:

* Nombres claros para clases, métodos y variables.
* Métodos pequeños y reutilizables.
* Eliminación de código duplicado.
* Reducción de comentarios innecesarios.
* Mejor organización de paquetes.

Etapa 3: Aplicación de Principios SOLID

Se aplicaron los principios SOLID:

SRP (Single Responsibility Principle)
OCP (Open/Closed Principle)
LSP (Liskov Substitution Principle)
ISP (Interface Segregation Principle)
DIP (Dependency Inversion Principle)

Etapa 4: Implementación del Patrón MVC

Modelo (Model)

* ContenidoAudiovisual
* Pelicula
* SerieDeTV
* Documental
* Actor
* Temporada
* Investigador

Vista (View)

VistaContenido

Permite la interacción del usuario mediante consola.

Controlador (Controller)
ControladorContenido
Coordina la comunicación entre el modelo y la vista.

Etapa 5: Pruebas Unitarias

Se implementaron pruebas unitarias utilizando JUnit 5.

Clases probadas:

* ActorTest
* InvestigadorTest
* TemporadaTest
* PeliculaTest
* SerieDeTVTest
* DocumentalTest


Cómo Ejecutar el Proyecto

 Eclipse

1. Abrir Eclipse.
2. Seleccionar:

   * File → Import
   * Existing Projects into Workspace
3. Seleccionar la carpeta del proyecto.
4. Ejecutar la clase principal:
o la clase que inicialice el controlador.
Cómo Ejecutar las Pruebas

1. Abrir la carpeta:
`text
test/tests
2. Seleccionar cualquier clase de prueba.
3. Ejecutar:
`text
Run As → JUnit Test

Diagrama UML

El proyecto incluye un diagrama UML actualizado que representa:

* Herencia entre ContenidoAudiovisual y sus subclases.
* Composición con Actor, Temporada e Investigador.
* Arquitectura MVC.
* Clases de persistencia.


