# TourneyManager

## 1. Temática y autores
La aplicación TourneyManager está dedicada a clubs de eSports para manejar sus datos, nombre, jugadores, juegos, crear torneos y que se inscriban los equipos para ayudar a gestionar en los torneos que se hayan apuntado.

- Sergio Github: SergiusCap
- Nabil Github: roterfile81

## 2. Capturas de la aplicación


Ventana Equipo modo claro <br>![Pestaña Equipo en tema claro](capturas/Equipos.png)<br>
Ventana torneo modo oscuro <br>![Ventana torneo en tema oscuro](capturas/Torneo_Oscuro.png)<br>
Ventana inscripciones <br>![Ventana inscripciones](capturas/inscripciones.png)<br>
Ventana Añadir equipo <br>![Diálogo de Añadir equipo](capturas/Nuevo_equipo.png)<br>
Ventana Añadir torneo <br>![Diálogo de Añadir torneo](capturas/Nuevo_Torneo.png)<br>
Ventana Añadir jugador <br>![Diálogo de Añadir jugador](capturas/Nuevo_Jugador.png)<br>
Ventana Añadir inscripcion <br>![Diálogo de Añadir inscripcion](capturas/Nueva_inscripcion.png)<br>
Ventana Editar catalogos <br>![Diálogo de Editar catalogos](capturas/Editar_Catalogos.png)<br>
Ventana de clasificación <br>![clasificación](capturas/Clasificacion.png)<br>
Ventana de ranking global <br>![ranking global](capturas/Ranking_Global.png)<br>

## 3. Requisitos del sistema
- **Con el instalador:** Windows(64 bits) 10 u 11, No hace falta ningún java
- **Con el JAR:** Cualquier ordenador con java 21 o superior

## 4. Instalación paso a paso
### Con el instalador

1. Descargamos el .exe https://github.com/SergiusCap/Practica-2/releases/tag/v1.0
2. Abrimos el .exe y nos saldrá la siguiente pantalla <br>![smartscreen](capturas/Smartscreen1.png)<br> Le damos click en "más información"<br>![smartscreen2](capturas/SmartScreen2.png)<br> y ejecutamos de todas formas<br>
3. ![primera pantalla](capturas/Primera.png)
4. ![segunda pantalla](capturas/Segunda.png)<br> elegimos la carpeta donde se va a instalar
5. ![tercera pantalla](capturas/Tercera.png)<br>instalar
6. ![cuarta pantalla](capturas/Final.png)<br>finalizar
7. ![app](capturas/app.png)<br> y ya la tenemos instalada
### Con el JAR
1. Comprobamos que tenemos java 21 o superior con el comando en la terminal "java -version"
2. Descargamos el .jar https://github.com/SergiusCap/Practica-2/releases/tag/v1.0
3. Lo ejecutamos dando doble click o escribiendo el comando java -jar y se crea la base de datos en tu carpeta usuario con los datos de prueba.


## 5. Uso rápido
1. Añadir a un equipo y sus jugadores.

Pestaña Equipos -> Edición -> Nuevo (Ctrl+N) -> rellenar el formulario.
Seleccionar el equipo -> en el panel de abajo, Añadir jugadores con su rol.

2. Crear un torneo y añadir a los equipos
Pestaña Torneos -> Edición -> Nuevo.
Pestaña Inscripciones -> Nuevo -> elegir equipo y torneo.(Máximo 16 equipos por torneo)

3. Anotar las posiciones de cada equipo
Pestaña Inscripciones -> seleccionar una -> Edición -> Editar (Ctrl+E) -> poner la posición.
(No se puede repetir posición en un mismo torneo)

4. Ver la clasificación y el ranking
Ver -> Clasificación: la pestaña del torneo y el ranking global. (también desde la pestaña ver se puede cambiar el color del programa)

## 6. Configuración y administración
- **Dónde está la base de datos:** C:\Users\"Tu usuario"\.tourneymanager\tourneymanager.db
- **Copia de seguridad y restauración:** Para copiar los datos simplemente primero cierras el programa y copias el .db en cualquier lado y para restaurarla la pones en la misma carpeta.
- **Empezar de cero:** Cierras la app y borras el .db y ejecutas de nuevo la app
- **Desinstalar:** Aplicaciones -> Aplicaciones instaladas -> buscas "TourneyManager" -> click en 3 puntitos y desinstalar. Al desinstalar la app la base de datos se queda en la carpeta y tienes que borrarlo tu mismo<br>![app](capturas/appinstalada.png)

## 7. Métodos de empaquetado

| Método | Qué es | Ventajas | Inconvenientes | Cuándo usarlo |
|---|---|---|---|---|
| JAR normal |El jar que genera netbeans | Es un archivo pequeño|necesita la carpeta lib/ con las librerias y java instalado| Mientras se hace la app|
| JAR con dependencias | es el .jar de la app|Es un archivo que funciona en cualquier sitio | Necesitas java 21 o superior| Cuando tienes java o para que un amigo lo pruebe|
| Imagen de aplicación |La carpeta que se genera con jpackage con un exe y un java |No necesita java y se abre con un doble click |Es un archivo pesado | Para llevarlo en un pen y que funcione donde quieras|
| Instalador nativo |El .exe de la app |Se ejecuta directamente y tiene todo dentro |Solo funciona en windows y sale el aviso de SmartScreen |Es para el usuario final |

## 8. Estructura del paquete

```
C:\USERS\SERGI\DESKTOP\EMPAQUETADO\SALIDA\TOURNEYMANAGER
|   TourneyManager.exe
|
+---app
|       .jpackage.xml
|       TourneyManager-1.0.jar
|       TourneyManager.cfg
|
\---runtime
    |   release
    |
    +---bin
    |   |   awt.dll
    |   |   java.dll
    |   |   net.dll
    |   |   ...
    |   |
    |   \---server
    |           jvm.dll
    |
    +---conf
    |       ...
    |
    +---legal
    |   +---java.base
    |   +---java.desktop
    |   +---java.sql
    |   |   ...
    |
    \---lib
        |   modules
        |   ...
```
TourneyManager.exe: un ejecutable de Windows que inicia el Java de runtime y le dice que ejecute el JAR.<br>
TourneyManager-1.0.jar: el JAR con dependencias.<br>
TourneyManager.cfg: un archivo de texto con la configuración de qué JAR usar y cuál es la clase main.<br>
.jpackage.xml: información que guarda jpackage sobre el paquete.<br>
runtime: Es un Java que jpackage mete dentro, y por eso no hace falta tener Java instalado.<br>
bin\server\jvm.dll: la máquina virtual de Java.<br>
lib\modules: las clases de Java.<br>

Qué copia el instalador: Copia la carpeta entera a "C:\Program Files\TourneyManager" también crea la entrada del menú Inicio, el acceso directo del escritorio y el registro en Configuración -> Aplicaciones para poder desinstalarlo.