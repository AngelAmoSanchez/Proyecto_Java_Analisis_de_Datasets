# Proyecto del Segundo Cuatrimestre Fundamentos de Programación (Curso 2022/23)
Autor/a: Angel Amo Sanchez   uvus:YTR7670

En este proyecto se podrá encontrar información sobre una amplia variedad de cursos impartidos de forma online por distintas plataformas educativas. Además, se realizará lectura y trata de esta información con un objetivo informativo y estadístico.


## Estructura de las carpetas del proyecto

* **/src**: Contiene los diferentes archivos que forman parte del proyecto.
    * **fp.institucion**: Paquete que contiene los tipos del proyecto.
    * **fp.institucion.test**: Paquete que contiene las clases de test del proyecto.
    * **fp.common**: Paquete que contiene los tipos auxiliares del proyecto.
    * **fp.utiles**:  Paquete que contiene las clases de utilidad. 

* **/data**: Contiene el dataset del proyecto
    * **courses.csv**: Archivo csv en el que se almacenan todos los cursos educativos disponibles.
* **/doc**: Contiene documentos adicionales que forman parte del proyecto.
    
## Estructura del *dataset*

El dataset original "Online Courses from Harvard and MIT" se puede obtener de la URL [https://www.kaggle.com/datasets/edx/course-study]. Originalmente tiene 23 columnas y cada fila contiene datos sobre distintos cursos online impartidos por las plataformas de Harvard y MIT. A continuación se describen las 9 columnas tomadas del dataset original para este proyecto:

* **Institution**: de tipo cadena, almacena las dos instituciones que imparten los cursos (MIT y Harvard).
* **Launch_Date**: de tipo fecha, indica la fecha en la que comienza el curso.
* **Course Title**: de tipo cadena, indica el nombre/título del curso en cuestion.
* **Instructors**: de tipo cadena, contiene los profesores y/o instructores de cada curso, pudiendo repetirse o existir distintas combinaciones.
* **Payment_Certificate**: de tipo booleano, representa si el curso en cuestión es de pago (1) o no (0).
* **Participants**: de tipo entero, muestra el número total de personas que se encuentran tomando o han finalizado el curso.
* **Total_Course_Hours**: de tipo decimal, representa la media de horas que los alumnos han necesitado para realizar el curso.
* **% Male**: de tipo decimal, muestra el procentaje de hombres del total de los participantes de cada curso, forma parte de la propiedad auxiliar  _porcGenero_ .
* **% Female**: de tipo decimal, muestra el procentaje de mujeres del total de los participantes de cada curso, forma parte de la propiedad auxiliar  _porcGenero_ .


## Tipos implementados

Los tipos que se han implementado en el proyecto son los siguientes:

### Tipo Base
Representa un curso online concreto.

**Propiedades**:

- _institucion_ : de tipo  _Enumerate_ , es consultable y modificable. Almacena las instituciones que imparten los cursos. Puede tomar los valores: MITx y HarvardX.
- _fechaComienzo_ : de tipo  _LocalDate_ , es consultable y modificable. Indica la fecha en la que comienza el curso.
- _titulo_ : de tipo  _String_ , es consultable y modificable. Indica el nombre/título del curso.
- _instructores_ : de tipo  _List<String>_ , es consultable y modificable. Lista que contiene los profesores y/o instructores de cada curso.
- _certificadoPago_ : de tipo  _Boolean_ , es consultable y modificable. Representa si el curso en cuestión es de pago (1, true) o no (0, false).
- _participantes_ : de tipo  _Integer_ , es consultable y modificable. Muestra el número de personas que se encuentran tomando el curso.
- _duracionMedia_ : de tipo  _Double_ , es consultable y modificable. Representa la media de horas que los alumnos han necesitado para realizar el curso.
- _porcGenero_ : de tipo  _Genero_ , es consultable y modificable. Función auxiliar que muestra el procentaje de hombres y de mujeres que han tomado el curso.
- _numInstructores_ : de tipo  _Integer_ ,es consultable. Devuelve la cantidad de instructores que tiene un curso.
- _alumnos_ : de tipo  _Long_ ,es consultable. Devuelve la cantidad de participantes masculinos que tiene un curso.
- _alumnas_ : de tipo  _Long_ ,es consultable. Devuelve la cantidad de participantes femeninas que tiene un curso.


**Constructores**: 

- C1: Tiene un parámetro por cada propiedad básica del tipo.
- C2: Crea un objeto de tipo "CursoImpl" a partir de los siguientes parámetros: "Empresa institucion, String titulo, Boolean certificadoPago, Double duracionMedia, Genero porcGenero". Poniendo los participantes a 0, la lista de instructores vacía y la fecha de comienzo nula.


**Restricciones**:
 
- R1: La duracion media debe ser mayor o igual que 0.
- R2: La cantidad de participantes en el curso debe ser mayor o igual que cero.
- R3: El nombre del curso no puede ser una cadena vacia.

**Criterio de igualdad**: Dos cursos son iguales si todas sus propiedades son iguales.

**Criterio de ordenación**: Su orden natural se ordena por fecha de comienzo y por el número de participantes de los cursos.

#### Tipos auxiliares

- Empresa, enumerado. Puede tomar los valores MITx, HarvardX.
- Genero, funcion auxiliar. Muestra el porcenta de hombres y de mujeres de un curso, de forma (PorcHombres, PorcMujeres). 

### Factoría - FactoriaCursos
Clase de factoría para construir objetos de tipo Curso.

- _Curso leerCursos(String courses)_ : Crea un objeto de tipo Curso a partir de la información recogida en el archivo csv, cuya ruta se da como parámetro.
- _CursoImpl parsearCurso(String linea)_ : Divide todo el texto en partes (o trozos) para luego poder leer cada parte de la forma deseada.
- _Genero parseaLista(String s)_ : Interpreta los datos en forma de lista que entran por el fichero csv y hace que se muestren individualmente.
- _Boolean parseaBool(String cadena)_ : Interpreta los datos (0 y 1) que entran por el fichero csv y hace que se muestren de forma booleana (false y true respectivamente).

### Tipo Contenedor
Clase contenedora de los objetos de tipo Curso.

**Propiedades**:

- _cursos_ , de tipo  _List<CursoImpl>_ , consultable. Lista de cursos online. 
- _NumCursos_ , de tipo  _Integer_ , consultable. Muestra la cantidad de cursos. 

**Constructores**: 

- C1: Constructor con todas las propiedades básicas (excepto la colección), que crea un objeto de tipo Cursos sin ningún curso en la colección.
- C2: Constructor con un parámetro de tipo Collection<CursoImpl>. Crea un objeto de tipo Cursos con los cursos incluidos en la colección dada como parámetro.

**Criterio de igualdad**: Dos cursos son iguales si todas sus propiedades lo son.

**Otras operaciones**:
 
- _void anadirCurso(CursoImpl c)_ : Añade un curso al objeto.
- _void anadirColecCurso(List<CursoImpl> l)_ : Añade un curso al objeto.
- _void eliminaCurso(CursoImpl c)_ : Elimina un curso del objeto.
- _Boolean existeCursoPython(String palabra, Integer partic)_ : Muestra true si existe un curso con las caracteristicas o false si no existe.
- _Integer sumaTotalParticipantes()_ : Tipo suma que calcula la cantidad total de participantes en todos los cursos.
- _Set<CursoImpl> getCursosPagoMujeres()_ : Selección filtrada por cursos con certificado y con más participantes mujeres que hombres.
- _Map<Integer, List<CursoImpl>> getCursosPorAnyo()_ : Devuelve un Map en el que las claves son el año en el que empezó el curso y los valores son una colección de tipo lista con los cursos de cada año.
- _Map<String, Long> getNumeroCursosInstructores()_ : Mapa acumulador que relaciona cada instructor con la cantidad de cursos que imparte.

*Tercera Entrega*
- _Boolean existeCursoPythonStream()_ : Tipo existe por Stream. 
- _Integer sumaTotalParticipantesStream()_ : Tipo suma para calcular la cantidad total de participantes en todos los cursos por Stream.
- _Set<CursoImpl> getCursosPagoMujeresStream()_ : Selección filtrada por cursos con certificado y con más participantes mujeres que hombres por Stream.
- _CursoImpl getCursoMasLargo()_ : Curso filtrado por Stream con la duración más larga.
- _List<CursoImpl> getCursosGratisOrdenados()_ : Selección filtrada por cursos gratuitos y ordenada según la fecha de comienzo por Stream.
- _Map<Integer, List<CursoImpl>> getCursosPorAnyoStream()_ : Devuelve un Map en el que las claves son el año en el que empezó el curso y los valores son una colección de tipo lista con los cursos de cada año.
- _Map<Empresa, Set<Integer>> getNumInstructoresPorInstitucion()_ : Devuelve un Map que asocia a cada institucion un conjunto con la cantidad de instructores en los cursos impartidos.
- _Map<Boolean, CursoImpl> getCursoMasLargoPago()_ : Devuelve un Map que asocia el valor true o false si el curso es de pago o no, con el curso más largo de cada tipo.
- _SortedMap<Integer, List<CursoImpl>> getNumInstructoresMayoriaFemenina()_ : Devuelve un SortedMap que tiene como clave el número de instructores de cada clase y de valor los n cursos ordenados por el porcentaje más alto de alumnas.
- _LocalDate getFechaMasComunHarvard()_ : Devuelve, a partir de un Map, la fecha del curso más común de toda la plataforma Harvard.

