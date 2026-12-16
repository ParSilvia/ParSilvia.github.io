/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class AprendeJava{

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String opcion;

        do {
            mostrarMenu();
            // Se lee como texto para que una letra no rompa el programa
            opcion = entrada.hasNextLine() ? entrada.nextLine().trim() : "0";

            switch (opcion) {
                case "1":
                    temaKeywords(entrada);
                    break;
                case "2":
                    temaClases(entrada);
                    break;
                case "3":
                    temaControl(entrada);
                    break;
                case "4":
                    temaOperadores(entrada);
                    break;
                case "0":
                    System.out.println("\nHasta luego, nya~! Sigue practicando.");
                    break;
                default:
                    System.out.println("\nOpcion no valida, elige un numero del 0 al 4.");
            }

            if (!opcion.equals("0")) {
                System.out.println("\nPresiona ENTER para volver al menu...");
                if (entrada.hasNextLine()) {
                    entrada.nextLine();
                }
            }
        } while (!opcion.equals("0"));

        entrada.close();
    }

    static void mostrarMenu() {
        System.out.println("\n==========================================");
        System.out.println("   NEKO JAVA: aprende Java paso a pasito");
        System.out.println("                  /\\_/\\");
        System.out.println("                 ( o.o )");
        System.out.println("                  > ^ <");
        System.out.println("==========================================");
        System.out.println("1. Las keywords y variables, no son lo mismo");
        System.out.println("2. Como implementar clases sin morir en el intento");
        System.out.println("3. Como saber si usar codigo selectivo o enredarte entre bucles");
        System.out.println("4. Los operadores y como usarlos sin saber matematicas");
        System.out.println("0. Salir");
        System.out.print("Elige una opcion: ");
    }

    static void temaKeywords(Scanner entrada) {
        System.out.println("\n--- Keywords y variables ---");
        System.out.println("Imagina que Java es un idioma que tu computadora entiende.");
        System.out.println("Las KEYWORDS son palabras que ese idioma ya tiene apartadas.");
        System.out.println("Cada una significa algo fijo, por eso no puedes usarlas como nombre.");
        System.out.println("Ejemplos: int, class, if, for.");
        System.out.println("");
        System.out.println("Una VARIABLE es como una cajita con etiqueta donde guardas algo.");
        System.out.println("Tu eliges el nombre de la etiqueta y puedes cambiar lo que hay dentro.");
        System.out.println("");
        System.out.println("  int gatos = 3;   // crea la cajita \"gatos\" y guarda un 3");
        System.out.println("  gatos = 5;       // ahora la cajita guarda un 5");
        System.out.println("");
        System.out.println("int = que tipo de cosa cabe (numeros sin decimales).");
        System.out.println("gatos = el nombre que tu inventaste.");
        System.out.println("String sirve para texto:  String nombre = \"Michi\";");

        String[][] preguntas = {
            {"Que es una variable?", "Una cajita con nombre que guarda un dato", "Una palabra apartada por Java", "Un error del programa", "Un simbolo para sumar", "a", "", "Elegiste una keyword, que es una palabra que Java ya tiene apartada. Una variable es distinta: es una cajita que tu creas y a la que tu le pones nombre.", "Un error es algo que sale mal en el programa. Una variable, en cambio, es una herramienta muy util: guarda un dato para usarlo despues.", "El simbolo + es un operador, o sea, hace una accion con los datos. La variable es el lugar donde esos datos se guardan."},
            {"Cual de estas es una keyword?", "michi", "int", "edad", "gatos", "b", "michi es un nombre que cualquiera puede inventar. Java no le da ningun significado especial, a diferencia de int, que siempre indica un numero entero.", "", "edad es un nombre muy comun para una variable, pero lo elige quien programa. Las keywords son las que Java ya definio, como int o class.", "gatos es la etiqueta que nosotros le pusimos a una cajita. Podria llamarse de otra forma, mientras que una keyword no se puede cambiar."},
            {"Que guarda 'gatos' despues de: int gatos = 2; gatos = 7;", "2", "9", "7", "27", "c", "El 2 fue lo primero que se guardo. Despues, gatos = 7 saco el 2 y puso un 7, porque la cajita guarda un solo valor a la vez.", "El signo = no suma, solo guarda. Para sumar tendrias que escribir gatos = gatos + 7, y ahi si el resultado seria 9.", "", "Java no pega el 2 con el 7. Cada vez que usas = el valor nuevo reemplaza por completo al anterior."},
            {"Cual nombre NO puedes usar para una variable?", "class", "precio", "miNombre", "gato2", "a", "", "precio no es una palabra apartada, asi que puedes usarlo. En cambio, class le avisa a Java que vas a crear una clase.", "miNombre esta bien escrito: no tiene espacios y no es una keyword. La mayuscula en medio ayuda a leer mejor las dos palabras.", "Un nombre puede llevar numeros, siempre que no empiece con uno. Por eso gato2 es valido, pero 2gato no lo seria."},
            {"Que tipo usas para guardar un texto?", "int", "String", "for", "double", "b", "int solo acepta numeros enteros, como 3 o 25. Si intentas guardar texto ahi, el programa no compilara. Para texto se usa String.", "", "for no es un tipo de dato, es una keyword que sirve para repetir instrucciones. Para guardar palabras necesitas String.", "double sirve para numeros con decimales, como 2.5. Un texto va entre comillas y necesita el tipo String."},
        };
        hacerQuiz(entrada, preguntas);
    }

    static void temaClases(Scanner entrada) {
        System.out.println("\n--- Clases ---");
        System.out.println("Una CLASE es como el molde para hacer galletas.");
        System.out.println("Un OBJETO es cada galleta que sale de ese molde.");
        System.out.println("El molde dice que tiene (datos) y que puede hacer (acciones).");
        System.out.println("");
        System.out.println("  class Gato {");
        System.out.println("      String nombre;                  // lo que tiene");
        System.out.println("      void maullar() {                // lo que hace");
        System.out.println("          System.out.println(\"Miau\");");
        System.out.println("      }");
        System.out.println("  }");
        System.out.println("");
        System.out.println("Para crear un gato y usarlo:");
        System.out.println("  Gato michi = new Gato();   // new = fabrica uno nuevo");
        System.out.println("  michi.nombre = \"Michi\";    // le pones nombre");
        System.out.println("  michi.maullar();           // le pides que maulle");
        System.out.println("");
        System.out.println("Las acciones de una clase se llaman METODOS.");

        String[][] preguntas = {
            {"Que es una clase?", "Un molde para crear objetos", "Un tipo de bucle", "Un numero", "Un objeto ya creado", "a", "", "Un bucle sirve para repetir instrucciones. Una clase no repite nada: describe como seran los objetos, igual que un molde describe una galleta.", "Una clase puede guardar numeros, como la edad de un gato, pero es mucho mas que eso: junta datos y acciones en un solo molde.", "El objeto es lo que ya salio del molde, como michi. La clase es el molde mismo, Gato, con el que puedes crear muchos objetos."},
            {"Que palabra crea un objeto nuevo?", "make", "new", "class", "void", "b", "make parece logico porque significa hacer en ingles, pero Java no lo reconoce. La palabra que fabrica objetos es new.", "", "class se usa para dibujar el molde. Para sacar una galleta de ese molde, es decir, un objeto, se usa new.", "void se pone en un metodo que hace algo pero no entrega ningun resultado. No sirve para crear objetos, para eso esta new."},
            {"En: Gato michi = new Gato(); 'michi' es...", "La clase", "Un metodo", "Un objeto", "Una keyword", "c", "La clase aqui es Gato, la palabra que va al principio. michi es el nombre del gato en particular que creamos con ese molde.", "Un metodo es algo que el gato sabe hacer, y suele llevar parentesis, como maullar(). michi es quien puede hacer esa accion.", "", "Las keywords ya vienen definidas por Java. michi es un nombre inventado por nosotros para reconocer a ese objeto."},
            {"Como se llaman las acciones de una clase?", "Metodos", "Variables", "Objetos", "Moldes", "a", "", "Las variables de una clase guardan lo que el objeto tiene, como su nombre. Lo que el objeto hace se escribe en metodos.", "Un objeto es como el gato completo. Maullar o saltar son cosas que ese gato hace, y a esas acciones se les llama metodos.", "Molde es la comparacion que usamos para la clase entera. Las acciones que van dentro de ese molde se llaman metodos."},
            {"Como le pides a michi que maulle?", "maullar.michi();", "michi.maullar();", "new maullar();", "Gato maullar;", "b", "Escribiste primero la accion y luego el objeto. En Java se pone primero quien la hace, un punto y despues la accion: michi.maullar();", "", "new solo se usa para crear cosas nuevas. Como michi ya existe, basta con pedirle la accion usando un punto.", "Asi Java cree que quieres crear una variable llamada maullar. Para usar una accion necesitas el objeto, un punto, el metodo y parentesis."},
        };
        hacerQuiz(entrada, preguntas);
    }

    static void temaControl(Scanner entrada) {
        System.out.println("\n--- Selectivas o bucles ---");
        System.out.println("Preguntate: quiero ELEGIR algo o REPETIR algo?");
        System.out.println("");
        System.out.println("ELEGIR (codigo selectivo):");
        System.out.println("  if: \"si llueve, llevo paraguas; si no (else), no lo llevo\".");
        System.out.println("  switch: como este menu, muchas opciones y tomas una.");
        System.out.println("");
        System.out.println("REPETIR (bucles):");
        System.out.println("  for: sabes cuantas veces. \"Dar 5 croquetas\".");
        System.out.println("  while: no sabes cuantas. \"Jugar mientras el gato tenga ganas\".");
        System.out.println("  do-while: primero lo haces una vez y luego preguntas si repites.");
        System.out.println("");
        System.out.println("  for (int i = 0; i < 3; i++) {");
        System.out.println("      System.out.println(\"Miau\");   // aparece 3 veces");
        System.out.println("  }");

        String[][] preguntas = {
            {"Quieres decidir si alguien es mayor de edad. Que usas?", "if", "for", "while", "do-while", "a", "", "for se usa para repetir algo varias veces. Saber si alguien es mayor de edad se revisa una sola vez, asi que basta un if.", "while repite mientras la condicion siga siendo cierta. Si la edad no cambia, podria repetirse sin parar. Con if decides una sola vez.", "do-while hace algo primero y luego pregunta si repite. Aqui no queremos repetir, solo tomar una decision con if."},
            {"Vas a repetir algo 10 veces exactas. Que conviene mas?", "switch", "for", "if", "else", "b", "switch sirve para elegir un camino entre varias opciones, como en un menu. No repite nada por si solo. Para contar 10 veces usa for.", "", "if revisa una condicion y actua una sola vez. Para lograr 10 repeticiones tendrias que copiar codigo, y for lo hace por ti.", "else es la otra cara del if: lo que pasa cuando la condicion es falsa. No tiene contador ni repite, eso lo hace for."},
            {"Cual se ejecuta al menos una vez?", "for", "while", "do-while", "if", "c", "for pregunta antes de entrar. Si la condicion es falsa desde el inicio, no se ejecuta ni una vez. do-while primero actua y despues pregunta.", "while es como un guardia en la puerta: si la condicion es falsa, no te deja entrar. do-while te deja pasar una vez antes de preguntar.", "", "if no es un bucle. Si su condicion es falsa, lo de adentro se salta por completo. El que asegura una vuelta es do-while."},
            {"Que hace 'else'?", "Se ejecuta cuando el if no se cumple", "Repite el codigo", "Crea un objeto", "Termina el programa", "a", "", "else no repite nada. Solo ofrece un plan B para cuando el if no se cumple, como llevar lentes de sol si no llueve.", "else no crea cosas nuevas, de eso se encarga new. Su trabajo es decir que hacer cuando la condicion del if es falsa.", "else no cierra el programa. Despues de ejecutar el camino que corresponde, Java sigue con las lineas que vienen abajo."},
            {"Cuantos 'Miau' muestra: for (int i = 0; i < 3; i++)", "2", "3", "4", "Infinitos", "b", "El contador empieza en 0, no en 1. Da una vuelta con 0, otra con 1 y otra con 2, por lo que salen tres Miau.", "", "La condicion es i < 3, menor que 3. Cuando i llega a 3 ya no se cumple, asi que no hay una cuarta vuelta.", "Seria infinito si i nunca cambiara. Como i++ le suma 1 en cada vuelta, llega a 3 y el bucle termina."},
        };
        hacerQuiz(entrada, preguntas);
    }

    static void temaOperadores(Scanner entrada) {
        System.out.println("\n--- Operadores ---");
        System.out.println("Un operador es un simbolo que le pide a Java hacer algo con datos.");
        System.out.println("");
        System.out.println("PARA HACER CUENTAS (la computadora las hace por ti):");
        System.out.println("  +  sumar      -  restar      *  multiplicar      /  dividir");
        System.out.println("  %  lo que sobra al repartir. 7 % 2 da 1.");
        System.out.println("  Ojo: con numeros enteros, 7 / 2 da 3 (se quitan los decimales).");
        System.out.println("");
        System.out.println("PARA COMPARAR (la respuesta es si = true, o no = false):");
        System.out.println("  ==  es igual?     !=  es diferente?     >  mayor     <  menor");
        System.out.println("");
        System.out.println("PARA JUNTAR CONDICIONES:");
        System.out.println("  &&  se deben cumplir las dos");
        System.out.println("  ||  basta con una");
        System.out.println("  !   voltea la respuesta");
        System.out.println("");
        System.out.println("Un solo = guarda un valor; dos == preguntan si son iguales.");

        String[][] preguntas = {
            {"Cuanto da 9 % 4?", "1", "2", "5", "2.25", "a", "", "El 2 es cuantas veces cabe el 4 dentro del 9. El simbolo % no pide eso, sino lo que sobra: 9 - 8 = 1.", "Restaste el 4 una sola vez y quedaron 5, pero todavia cabe otro 4. Al quitarlo, sobra 1.", "2.25 sale al dividir 9 entre 4 con decimales. El simbolo % no divide de esa forma, solo entrega el sobrante."},
            {"Cual pregunta si dos numeros son iguales?", "=", "==", "!=", ">=", "b", "Un solo = sirve para guardar, como en gatos = 3. Para preguntar si dos cosas son iguales se usan dos: ==.", "", "El signo ! significa no. Por eso != pregunta si dos numeros son diferentes, justo lo contrario de lo que buscamos.", ">= responde true si el primero es mayor o igual, asi que 5 >= 3 es true aunque no sean iguales. Para igualdad exacta usa ==."},
            {"Que significa && ?", "Basta con una", "Voltea la respuesta", "Se deben cumplir las dos", "Sumar dos numeros", "c", "Cuando basta con que una condicion se cumpla se usa ||. Con && se exigen las dos, como tener boleto y ademas identificacion.", "Para voltear una respuesta se usa !, que cambia true por false. && sirve para pedir que dos condiciones se cumplan juntas.", "", "&& no hace cuentas, por eso no suma. Une dos preguntas de si o no y solo da true si ambas son ciertas."},
            {"Que responde 5 > 3?", "true", "false", "2", "5", "a", "", "El signo > pregunta si el de la izquierda es mayor. Como 5 si es mayor que 3, la respuesta es true.", "2 seria el resultado de 5 - 3. Aqui no estamos restando, solo preguntando algo que se contesta con true o false.", "El signo > no escoge el numero mas grande. Solo responde si la comparacion es verdadera o falsa."},
            {"Cuanto da 7 / 2 con numeros enteros?", "3.5", "3", "4", "1", "b", "3.5 es lo que dirias en una calculadora. Pero si los dos numeros son enteros, Java tira la parte decimal y deja 3.", "", "Java no redondea en esta division. Aunque el resultado real es 3.5, simplemente corta los decimales y queda 3.", "1 es lo que sobra al repartir 7 entre 2, y eso se pide con %. El signo / entrega cuantas veces cabe: 3."},
        };
        hacerQuiz(entrada, preguntas);
    }

    // Cada fila: pregunta, 4 opciones, letra correcta, 4 explicaciones
static void hacerQuiz(Scanner entrada, String[][] preguntas) {
    String letras = "abcd";
    int puntos = 0;
    System.out.println("\n*** QUIZ: responde con a, b, c o d (20 puntos cada una) ***");

    for (int i = 0; i < preguntas.length; i++) {
        String[] p = preguntas[i];
        System.out.println("\n" + (i + 1) + ". " + p[0]);

        // Mezclamos las opciones para que no se puedan adivinar
        List<Integer> orden = new ArrayList<>();
        Collections.addAll(orden, 0, 1, 2, 3);
        Collections.shuffle(orden);
        for (int j = 0; j < 4; j++) {
            System.out.println("  " + letras.charAt(j) + ") " + p[orden.get(j) + 1]);
        }

        // Pedimos la respuesta hasta que sea a, b, c o d
        String respuesta = "";
        boolean valida = false;
        while (!valida) {
            System.out.print("Tu respuesta: ");
            if (!entrada.hasNextLine()) {
                return;
            }
            respuesta = entrada.nextLine().trim().toLowerCase();
            valida = respuesta.length() == 1 && letras.contains(respuesta);
            if (!valida) {
                System.out.println("Respuesta no valida, ingresa a, b, c o d.");
            }
        }

        int elegida = orden.get(letras.indexOf(respuesta)); // posicion original
        int correcta = letras.indexOf(p[5]);
        if (elegida == correcta) {
            puntos += 20;
            System.out.println("Correcto, nya~! +20 puntos");
        } else {
            System.out.println("Casi! " + p[6 + elegida]);
            System.out.println("La correcta era " +
                letras.charAt(orden.indexOf(correcta)) + ") " + p[1 + correcta]);
        }
    }
    System.out.println("\nTu puntuacion: " + puntos + " de 100");
}
}
