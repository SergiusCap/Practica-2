# Uso de IA en la distribución (B5)

## 1. JAR con todas las dependencias (-post-jar)

**Qué necesitábamos:** un único TourneyManager-1.0.jar con sqlite-jdbc y
FlatLaf dentro, que arranque copiado solo, sin la carpeta lib/.

**Qué se preguntó:** cómo hacer el objetivo -post-jar de build.xml para
incluir las dependencias en el JAR.

**Qué se usó** (en build.xml):

```xml
<target name="-post-jar">
        <jar destfile="${dist.dir}/TourneyManager-1.0.jar"> 
            <zipfileset src="${dist.jar}" excludes="META-INF/MANIFEST.MF"/>
            <zipfileset src="lib/sqlite-jdbc-3.54.1.0.jar" excludes="META-INF/MANIFEST.MF,**/module-info.class"/>
            <zipfileset src="lib/flatlaf-3.7.2.jar" excludes="META-INF/MANIFEST.MF,**/module-info.class"/>
            <manifest>
                <attribute name="Main-Class" value="${main.class}"/>
                <attribute name="Multi-Release" value="true"/>
                <attribute name="Enable-Native-Access" value="ALL-UNNAMED"/>
            </manifest>
        </jar>
    </target>
```

**Justificación:**<br> 
**linea 1:** Target es una tarea de ant con el "name" post-jar lo que hace que se active despues de crear el jar<br>
**linea 2:** destfile crea un jar llamado en este caso "TourneyManager-1.0.jar" en la carpeta dist<br>
**linea 3:** zipfileset abre el jar del proyecto y copia su contenido dentro del nuevo jar excluye el MANIFEST.MF se quita porque cada JAR trae el suyo<br>
**linea 4 y 5:** Copia igual que antes en este caso las librerias haciendo que ya no sea necesaria la carpeta lib y excluye MANIFEST.MF y el module-info.class.<br>
**linea 6:** El manifest es un documento declara que clase es el main, multirelease se asegura que no haya fallos de versiones de java, enable-native-access SQLite usa una parte en código que no es java, y las versiones nuevas de Java avisa y el atributo da permiso a ese código nativo y así desaparece el aviso.<br>

**Comprobación:** En la carpeta dist estaba el .jar del manager lo movi al escritorio y al ejecutarse mostro la ventanaprincipal con los datos cargados, solo moviendo el .jar al escritorio sin nada mas

## 2. jpackage no se reconocía como comando

**Qué fallaba:** "jpackage" no se reconoce como un comando interno o externo.

**Qué se preguntó:** por qué no se reconocía jpackage.

**Qué se usó:** añadir C:\Program Files\Apache NetBeans\jdk\bin al Path
de las variables de entorno de usuario.

**Justificación:** 

**Qué es path:** PATH es una lista de carpetas donde Windows busca los programas al escribir un comando <br>
**Error que tuve:** Añadi primero en la carpeta path "C:\Program Files\Apache NetBeans\jdk" sin el bin que es donde estaba el .exe entonces seguia sin funcionar el comando, le pregunte otra vez y me corrigio el path para añadirlo y para que funcionase tuve que reiniciar el cmd para que se recargara el nuevo path y para comprobarlo ejecute jpackage --version y me devolvio la versión.<br>

## 3. WiX Toolset para generar el instalador

**Qué necesitábamos:** jpackage necesita WiX para crear el .exe.

**Qué se preguntó:** qué versión de WiX usar con jpackage y cómo instalarla.

**Qué se usó:** WiX Toolset v3.14, con C:\Program Files (x86)\WiX Toolset v3.14\bin
en el Path.

**Justificación:** Entre al github busque el .exe que era la version 3.14 y la descargue e instale, para crear el instalador de la aplicacion en windows, luego de instalarla tuve que hacer lo mismo que con el jpackage añadirlo al path para que con los comandos encuentre el .exe y para comprobarlo use el comando ``candle -?`` para ver si estaba bien instalado y en el path, una vez hecho esto ejecute el comando "jpackage --type exe" para generar el instalador TourneyManager-1.0.0.exe

## 4. App-image e instalador con jpackage

**Qué necesitábamos:** la imagen de aplicación (para la estructura del README)
y el instalador de Windows con nombre, versión, autor, icono y menú Inicio.

**Qué se preguntó:** los comandos de jpackage para app-image y exe.

**Qué se usó:**<br>
• El de --type app-image. crea una carpeta con la aplicación ya montada<br>
```
jpackage --type app-image ^
  --name TourneyManager ^
  --app-version 1.0.0 ^
  --vendor "Sergio y Nabil" ^
  --input entrada ^
  --main-jar TourneyManager-1.0.jar ^
  --main-class es.izquierdofp.tourneymanager.Main ^
  --icon "C:\Users\sergi\Documents\NetBeansProjects\Practica-2\recursos\icono.ico" ^
  --dest salida
```


• El de --type exe. crea un único archivo instalador con asistente<br>
```
jpackage --type exe ^
  --name TourneyManager ^
  --app-version 1.0.0 ^
  --vendor "Sergio y Nabil" ^
  --description "Gestor de torneos de eSports" ^
  --input entrada ^
  --main-jar TourneyManager-1.0.jar ^
  --main-class es.izquierdofp.tourneymanager.Main ^
  --icon "C:\Users\sergi\Documents\NetBeansProjects\Practica-2\recursos\icono.ico" ^
  --win-menu ^
  --win-menu-group TourneyManager ^
  --win-shortcut ^
  --win-dir-chooser ^
  --dest salida
  ```




**Justificación:** 
--name, --app-version, --vendor,--description ,--icon<br>
El nombre de la aplicacion, la versión 1.0.0, Sergio y nabil autores,descripcion de la app ,el icono <br> 
--input, --main-jar <br>
Dónde está el JAR y cuál es <br>
--main-class<br>
Qué clase arranca el programa <br>
--win-menu, --win-shortcut, --win-dir-chooser,--win-menu-group<br>
La entrada en el menú Inicio, el acceso directo en el escritorio y la opción de elegir carpeta al instalar,agrupa la aplicacion en su carpeta propia <br>
--dest <br>
Dónde se guarda el resultado <br>
La carpeta entrada le dice al jpackage que coja los jar de la carpeta que estan dentro y tambien los mete todos los que encuentre en esa carpeta.<br>
La carpeta salida/runtime tiene un java completo que jpackage creo automaticamente para que funcione en cualquier pc aun que no tenga java<br>
Abri el .exe y ejecuto la aplicación, el instalador me instalo el programa con 4 pantallas 