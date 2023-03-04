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

### Factoría - FactoriaClases
Clase de factoría para construir objetos de tipo Curso.

- _Curso leerClases(String courses)_ : Crea un objeto de tipo Curso a partir de la información recogida en el archivo csv, cuya ruta se da como parámetro.
- _Genero parseaGenero(String s)_ : Interpreta los datos que entran por el fichero csv y hace que se muestren de la forma deseada.
- _Boolean parseaBool(String cadena)_ : Interpreta los datos (0 y 1) que entran por el fichero csv y hace que se muestren de forma booleana (false y true respectivamente).

### Tipo Contenedor
Clase contenedora de los objetos de tipo Clase.

**Propiedades**:

- _propiedad1_, de tipo \<Tipo1\>, consultable. 
- _propiedad2_, de tipo \<Tipo2\>, consultable y modificable. 
- ...

**Constructores**: 

- C1: Descripción del constructor 1.
- C2: Descripción del constructor 2.
- ...

**Restricciones**:
 
- R1: Descripción de la restricción 1.
- R2: Descripción de la restricción 2. 
- ...

**Criterio de igualdad**: Dos cursos son iguales si todas sus propiedades lo son.

**Criterio de ordenación**: Describir el criterio de ordenación (si lo hay).

**Otras operaciones**:
 
-	_método 1_: Descripción del método 1.
- ...
