# LiterAlura

## Descripción:
Corresponde al segundo challenge del programa Oracle Next Education de AluraLatam.
Este desafío consiste en desarrollar un catálogo de libros, donde podamos almacenarlos y sus datos
en una base de datos para posteriormente consultar información puntual de los datos guardados.

### Guía de usuario:
La aplicación cuenta con un menú con 5 opciones, donde podremos buscar libros mediante el consumo de una API
la cual es gratuita y procede de Gutendex una plataforma llamada Project Gutenberg, que cuenta con más 
de 70.000 libros en distintos idiomas.

A través de la opción 1 podremos buscar libros por el nombre. De la API obtendremos la respuesta del libro buscado
en formato JSON la cual manipulamos, mapeamos y almacenamos en la base de datos la información más relevante como:

+ Id del libro
+ Nombre del libro
+ Idioma
+ Número de descargas
+ Autor
+ Id del autor
+ Fecha de nacimiento
+ Fecha de fallecimiento


La aplicación también cuenta con opciones que nos permiten consultar las fichas de todos los libros buscados y almacenados, 
también podemos buscar la ficha de los autores de los libros,
podemos buscar en la base de datos los libros por su idioma,
y además podemos buscar específicamente autores que estaban vivos en un año que el usuario necesite buscar.

Este código fue desarrollado en JAVA, el IDE utilizado es Intellij IDEA, la base de datos utilizada en este proyecto es PostgreSQL.
El entorno fue creado con Spring initializr usando Maven 4.0.0, packaging Jar.