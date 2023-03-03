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

El dataset original "Online Courses from Harvard and MIT" se puede obtener de la URL [https://www.kaggle.com/datasets/edx/course-study]. Originalmente tiene 23 columnas y cada fila contiene datos sobre distintos cursos online impartidos por las plataformas de Harvard y MIT. A continuación se describen las 8 columnas tomadas del dataset original para este proyecto:

* **institucion**: de tipo Enumerate, almacena las instituciones que imparten los cursos. Puede tomar los valores: MITx y HarvardX.
* **fechaComienzo**: de tipo LocalDate, indica la fecha en la que comienza el curso.
* **titulo**: de tipo String, indica el nombre/título del curso.
* **instructores**: de tipo List<String, lista que contiene los profesores y/o instructores de cada curso.
* **certificadoPago**: de tipo Boolean, representa si el curso en cuestión es de pago (1, true) o no (0, false).
* **participantes**: de tipo Integer, muestra el número de personas que se encuentran tomando el curso.
* **duracionMedia**: de tipo Double, representa la media de horas que los alumnos han necesitado para realizar el curso.
* **porcGenero**: de tipo Genero, función derivada que muestra el procentaje de hombres y de mujeres que han tomado el curso.



## Tipos implementados

Los tipos que se han implementado en el proyecto son los siguientes:


### Tipo Base
Descripción breve del tipo base.

**Propiedades**:

- _propiedad1_, de tipo \<Tipo1\>, consultable. 
- _propiedad2_, de tipo \<Tipo2\>, consultable y modificable. 
- ...


**Constructores**: 

- C1: Tiene un parámetro por cada propiedad básica del tipo.
- C2: Crea un objeto de tipo "CursoImpl" a partir de los siguientes parámetros: "Empresa institucion, String titulo, Boolean certificadoPago, Double duracionMedia, Genero porcGenero". Poniendo los participantes a 0, la lista de instructores vacía y la fecha de comienzo vacía.


**Restricciones**:
 
- R1: Descripción de la restricción 1.
- R2: Descripción de la restricción 2.
- ...

**Criterio de igualdad**: Describir el criterio de igualdad

**Criterio de ordenación**: Describir el criterio de ordenación (si lo hay).

**Otras operaciones**:
 
-	_método 1_: Descripción del método 1.
- ...

#### Tipos auxiliares
Descripción de los tipos auxiliares que sean necesarios añadir al proyecto.

### Factoría
Descripción breve de la factoría.

- _método 1_: Descripción del método 1.
-	_método 2_: Descripción del método 2.

### Tipo Contenedor

Descripción breve del tipo contenedor.

**Propiedades**:

- _propiedad1_, de tipo \<Tipo1\>, consultable. 
- _propiedad2_, de tipo \<Tipo2\>, consultable y modificable. 
- ...
- 
**Constructores**: 

- C1: Descripción del constructor 1.
- C2: Descripción del constructor 2.
- ...

**Restricciones**:
 
- R1: Descripción de la restricción 1.
- R2: Descripción de la restricción 2.
- ...
- 
**Criterio de igualdad**: Describir el criterio de igualdad

**Criterio de ordenación**: Describir el criterio de ordenación (si lo hay).

**Otras operaciones**:
 
-	_método 1_: Descripción del método 1.
- ...
