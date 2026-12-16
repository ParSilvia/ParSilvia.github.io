# ParSilvia.github.io

## NEKO JAVA: Aprende Java fácil y rápido mediante Quizzes

## Integrantes:

-Silvia Verónica Moreno Paredes

-Santiago López Hernández

-Yaretzi Camila Prado Martínez

## Idea del proyecto:

Este programa esta especialmente dirigido para las personas que tienen dificultad para aprender el lenguaje de programación "JAVA" o para gente que esta iniciando a usarlo, buscamos que sea un aprendizaje divertido y que sea eficiente.
Una de sus características principales es que llama la atención del usuario con un arte ASCII al iniciar y lo recibe amablemente. También emplea ejemplos relacionados con gatos para explicar conceptos de programación, haciendo que las lecciones sean mas divertidas o curiosas.
En lugar de utilizar definiciones demasiado técnicas, el programa presenta comparaciones cotidianas. Por ejemplo, explica que una variable es como una cajita con una etiqueta, que una clase es como un molde de galletas y que un ciclo for es como repetir una acción cierta cantidad de veces.
Los temas tienen títulos con un toque de humor para hacer que aprender Java sea menos aburrido. Además, cuenta con explicaciones que le enseñan al usuario el por qué una respuesta es incorrecta y cuál era la opción correcta. Las respuestas de los cuestionarios también se mezclan para evitar que el usuario memorice las letras.

## ¿Cómo funciona?:

Este es un programa de cuestionarios dependiendo el tema de tu elección, cada quiz tiene 5 preguntas y los temas a elegir son los siguientes:

1.-Las keywords y variables, no son lo mismo
2.-Cómo implementar clases sin morir en el intento
3.-Cómo saber si usar código selectivo o enredarte entre bucles
4.-Los operadores y cómo usarlos sin saber matemáticas

El programa utiliza un sistema de puntuación en el que cada respuesta correcta vale 20 puntos, por lo que cada cuestionario tiene un máximo de 100 puntos. Al terminar, se muestra el resultado obtenido por el usuario.
Cuando una respuesta es correcta, aparece un mensaje de felicitación, pero cuando es incorrecta, el programa ofrece una explicación más detallada para ayudar a comprender el error.
También cuenta con validación de entradas, si el usuario escribe una letra cuando se espera un número, introduce un valor fuera del rango permitido o deja la respuesta vacía, el programa muestra un aviso y vuelve a solicitar el dato sin cerrarse.
El menú principal se mantiene activo hasta que el usuario selecciona la opción 0 para salir del programa.

## ¿Cómo ejecutarlo?:

Para ejecutar el programa puedes usar un compilador de Java en línea (por ejemplo, Programiz) desde el navegador, o instalar en tu computadora un programa que permita ejecutar Java. Si usas un compilador en línea, borra el código de ejemplo que trae al abrirlo, pega el contenido del archivo src/AprendeJava.java y presiona Run.

## Inteligencia artificial utilizada:

La inteligencia artificial utilizada para desarrollar el proyecto fue Claude, de Anthropic. Elegimos esta IA debido a que es una herramienta popular entre la programación, suele tener resultados eficaces y fue una recomendación de nuestro profesor al inicio de año escolar.

## Prompts e iteraciones:

En el Prompt No. 1 se solicitó una primera versión del programa que incluyera un menú con los cuatro temas y una pequeña lección para cada uno.
En la segunda iteración se mejoraron las explicaciones para hacerlas más sencillas y se agregaron cuestionarios de cinco preguntas por tema.
En la la tercera iteración se estableció un sistema de puntuación de 20 puntos por pregunta, cuatro opciones de respuesta y explicaciones para las respuestas incorrectas.
En la cuarta iteración se solicitaron explicaciones más completas cuando el usuario se equivocara, con el propósito de mejorar la retroalimentación.

Posteriormente, se realizó una corrección con ayuda de Claude, ya que durante las pruebas se identificó que el cuestionario no avisaba cuando se escribía una respuesta inválida o se dejaba el espacio vacío. Para solucionar el problema, se modificó el método hacerQuiz, agregando un mensaje de advertencia y una nueva solicitud de respuesta y finalmente, se escribió el Prompt No. 2, que reúne las instrucciones completas del proyecto, incluyendo el rol, el contexto, los objetivos, los temas, las funcionalidades, las restricciones técnicas, el manejo de errores, el formato de salida y un ejemplo de interacción(Este segundo prompt se elaboró después de las iteraciones, siguiendo las indicaciones de la actividad).

## Pruebas:

Las capturas de cada caso están en el PDF adjuntado en el commit, en la sección "Casos ordenados".
Hubo una falla el quiz no avisaba al escribir una respuesta inválida o vacía. Se corrigió el método `hacerQuiz` (con ayuda de Claude) y los casos 5 y 6 lo comprueban.
