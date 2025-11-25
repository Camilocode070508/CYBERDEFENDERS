package lab_final_angp_capq_frb;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author galison
 */
public class Lab_final_ANGP_CAPQ_FRB {

    public static void main(String[] args) {
        Scanner rd = new Scanner(System.in);
        Random rn = new Random();

        int opcSeccion = -1;
        int opcJuego = -1;
        String op = "si", opcas, inv;
                
        int c1 = 1, c2 = 2, c3 = 3, c4 = 4, c5 = 5, c6 = 6, c7 = 7, c8 = 8, c9 = 9, turn = 0, jug = 1, jugp, valid = 0, yes, ult = 0;
        int num, n1, n2, n3, n4, num1, num2, num3, num_1, f, p, num_i = 0, in = 1, num_u, o, u1, u2, u3, u4, nn4, nn3, nn2, nn1, uu1, uu2, uu3, uu4;
        int jugadores, virus_c, j1 = 0, j2 = 0, j3 = 0, j4 = 0, j5 = 0, j1_v = 0, j2_v = 0, j3_v = 0, j4_v = 0, j5_v = 0, jug_tur = 1, dado, s1 = 0, s2 = 0;
        int s3 = 0, s4 = 0, s5 = 0, dado1 = 0, ganador;
        int multiplicador, multiplicando, sumaParcial, m1, m2, numero, potencia;

        //MENÚ PRINCIPAL
        while (opcSeccion != 0) {

            //     MENÚ DE SECCIONES
            System.out.println("\n\n*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*");
            System.out.println("*                  ========== CYBERDEFENDERS ==========                 *");
            System.out.println("*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*");
            System.out.println("*                  ========== Menú Principal ==========                 *");
            System.out.println("*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*");
            System.out.println("                     1.    Miscelánea de Juegos 💻                        ");
            System.out.println("                     2.    Procesos matemáticos ➕ ➖ ✖ ➗                ");
            System.out.println("                     3.    Bonus ➕ ➖ ✖ ➗                               ");
            System.out.println("*************************************************************************");
            System.out.println("                     0.    Salir ❌                                     ");
            System.out.println("*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*");

            System.out.print("\nSeleccione la sección: ");
            opcSeccion = rd.nextInt();

            while (opcSeccion < 0 || opcSeccion > 3) {
                System.out.println("\n¡Ups! Seleccione una sección válida.");
                System.out.print("AQUÍ: ");
                opcSeccion = rd.nextInt();
            }

            switch (opcSeccion) {

                //     MISCELÁNEA DE JUEGOS
                case 1:
                    System.out.println("*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*");
                    System.out.println("                      Miscelánea de Juegos 💻                            ");
                    System.out.println("*************************************************************************");
                    System.out.println("                   1.    Conteniendo virus ❌                            ");
                    System.out.println("                   2.    Punto y fama 📍📌                               ");
                    System.out.println("                   3.    La margarita 🌼                                ");
                    System.out.println("*************************************************************************");
                    System.out.println("                   0.    Volver ❌                                       ");
                    System.out.println("*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*");

                    System.out.print("\nSeleccione su juego: ");
                    opcJuego = rd.nextInt();

                    while (opcJuego < 0 || opcJuego > 3) {
                        System.out.println("\n¡Ups! Opción no válida.");
                        System.out.print("AQUÍ: ");
                        opcJuego = rd.nextInt();
                    }

                    switch (opcJuego) {
                        case 1:
                            //Inicializo los servidores
                            s1 = 0;
                            s2 = 0;
                            s3 = 0;
                            s4 = 0;
                            s5 = 0;

                            System.out.println("CONTENIENDO VIRUS ");
                            System.out.println("¡Bienvenido a este juego!");
                            System.out.print("\n¿Cuántos jugadores participarán? (máximo 5): ");
                            jugadores = rd.nextInt();

                            while (jugadores < 1 || jugadores > 5) {
                                System.out.println("\n¡Ups! la cantidad " + jugadores + " no es válida, intenta nuevamente:");
                                jugadores = rd.nextInt();
                            }

                            System.out.println("\n¡Perfecto! Jugarán " + jugadores + " analistas de seguridad.");

                            System.out.println("\n*****************************************************************");
                            System.out.println("INSTRUCCIONES");
                            System.out.println("\n1. Todos iniciarán con la misma cantidad de virus.");
                            System.out.println("2. Un dado (1 a 6) define el servidor donde debes colocar un virus.");
                            System.out.println("3. Si el servidor está lleno → colapsa → recuperas todos los virus que tenía → pierdes turno.");
                            System.out.println("4. Si colocas el virus correctamente → sigues jugando tu turno.");
                            System.out.println("5. El primero en llegar a 0 virus gana.");
                            System.out.println("*****************************************************************");

                            System.out.println("\n¿Cuántos virus quieren usar al inicio?");
                            virus_c = rd.nextInt();

                            // Asignar virus a los jugadores
                            if (jugadores >= 1) {
                                j1_v = virus_c;
                            }
                            if (jugadores >= 2) {
                                j2_v = virus_c;
                            }
                            if (jugadores >= 3) {
                                j3_v = virus_c;
                            }
                            if (jugadores >= 4) {
                                j4_v = virus_c;
                            }
                            if (jugadores >= 5) {
                                j5_v = virus_c;
                            }

                            // Capacidades de los servidores
                            int cap1 = 1,
                             cap2 = 2,
                             cap3 = 3,
                             cap4 = 4,
                             cap5 = 5;

                            //inicializo el turno con el jugador 1
                            jug_tur = 1;

                            while ((jugadores >= 1 && j1_v > 0)
                                    && (jugadores < 2 || j2_v > 0)
                                    && (jugadores < 3 || j3_v > 0)
                                    && (jugadores < 4 || j4_v > 0)
                                    && (jugadores < 5 || j5_v > 0)) {

                                System.out.println("\n*****************************************************************");
                                System.out.println("TABLERO DE JUEGO");
                                System.out.println("* Servidor 1: " + s1 + "/" + cap1);
                                System.out.println("* Servidor 2: " + s2 + "/" + cap2);
                                System.out.println("* Servidor 3: " + s3 + "/" + cap3);
                                System.out.println("* Servidor 4: " + s4 + "/" + cap4);
                                System.out.println("* Servidor 5: " + s5 + "/" + cap5);
                                System.out.println("* Servidor 6: Ilimitado");
                                System.out.println("*****************************************************************");

                                //Indica los turnos
                                System.out.println("\nJugador " + jug_tur + ", ¡es tu turno!");

                                //el dado se ejecuta sin la variable inv, es parte de la experiencia 
                                System.out.println("Presiona cualquier tecla para lanzar el dado:");
                                inv = rd.next();
                                dado = rn.nextInt(6) + 1;
                                System.out.println("\nEl resultado es: " + dado + " → Servidor " + dado);

                                //variable que se actualiza y guarda la cantidad de virus dependiendo del jugador 
                                int virus_actual = 0;

                                if (jug_tur == 1) {
                                    virus_actual = j1_v;
                                }
                                if (jug_tur == 2) {
                                    virus_actual = j2_v;
                                }
                                if (jug_tur == 3) {
                                    virus_actual = j3_v;
                                }
                                if (jug_tur == 4) {
                                    virus_actual = j4_v;
                                }
                                if (jug_tur == 5) {
                                    virus_actual = j5_v;
                                }

                                int cambioTurno = 0; // El 0 hace que el jugador siga y el 1 pasa el turno

                                switch (dado) {
                                    case 1:
                                        // El jugador pierde un virus
                                        virus_actual = virus_actual - 1;
                                        // Se le suma 1 al servidor correspondiente al dado 
                                        s1++;
                                        //Si se sobrepasa el límite el jugador recupera el virus que ingresó, este se le suma a su partida y el servidor se restaura
                                        if (s1 > cap1) {
                                            System.out.println("\n¡Ups! has sobrecargado el servidor 1.");
                                            System.out.println("Recuperas " + (s1 - 1) + " virus.");
                                            virus_actual = virus_actual + (s1 - 1);
                                            s1 = 0;
                                            cambioTurno = 1;
                                        }
                                        break;

                                    case 2:
                                        virus_actual--;
                                        s2++;
                                        if (s2 > cap2) {
                                            System.out.println("\n¡Ups! has sobrecargado el servidor 2.");
                                            System.out.println("Recuperas " + (s2 - 1) + " virus.");
                                            virus_actual += (s2 - 1);
                                            s2 = 0;
                                            cambioTurno = 1;
                                        }
                                        break;

                                    case 3:
                                        virus_actual--;
                                        s3++;
                                        if (s3 > cap3) {
                                            System.out.println("\n¡Ups! has sobrecargado el servidor 3.");
                                            System.out.println("Recuperas " + (s3 - 1) + " virus.");
                                            virus_actual = virus_actual + (s3 - 1);
                                            s3 = 0;
                                            cambioTurno = 1;
                                        }
                                        break;

                                    case 4:
                                        virus_actual--;
                                        s4++;
                                        if (s4 > cap4) {
                                            System.out.println("\n¡Ups! has sobrecargado el servidor 4.");
                                            System.out.println("Recuperas " + (s4 - 1) + " virus.");
                                            virus_actual += (s4 - 1);
                                            s4 = 0;
                                            cambioTurno = 1;
                                        }
                                        break;

                                    case 5:
                                        virus_actual = virus_actual - 1;
                                        s5++;
                                        if (s5 > cap5) {
                                            System.out.println("\n¡Ups! has sobrecargado el servidor 5.");
                                            System.out.println("Recuperas " + (s5 - 1) + " virus.");
                                            virus_actual += (s5 - 1);
                                            s5 = 0;
                                            cambioTurno = 1;
                                        }
                                        break;

                                    case 6:
                                        virus_actual--;
                                        System.out.println("\n¡Felicidades! Has caído en el servidor infinito.");
                                        break;
                                }

                                // Guardar virus de regreso
                                if (jug_tur == 1) {
                                    j1_v = virus_actual;
                                }
                                if (jug_tur == 2) {
                                    j2_v = virus_actual;
                                }
                                if (jug_tur == 3) {
                                    j3_v = virus_actual;
                                }
                                if (jug_tur == 4) {
                                    j4_v = virus_actual;
                                }
                                if (jug_tur == 5) {
                                    j5_v = virus_actual;
                                }

                                System.out.println("Ahora tienes " + virus_actual + " virus, ¡ánimo!");

                                // Cambiar turno si colapsó
                                if (cambioTurno == 1) {
                                    jug_tur++;

                                    if (jug_tur > jugadores) {
                                        jug_tur = 1;
                                    }
                                }
                            }

                            System.out.println("\n***************************************************************");
                            System.out.println("¡EL JUGADOR " + jug_tur + " SE HA QUEDADO SIN VIRUS!");
                            System.out.println("***********************  TENEMOS UN GANADOR  ******************");
                            System.out.println("***************************************************************");

                            break;
                        case 2:
                            // Para determinar las cifras del número secreto
                            n1 = rn.nextInt(8) + 1;
                            num1 = n1 * 1000;

                            n2 = rn.nextInt(8) + 1;
                            num2 = n2 * 100;

                            n3 = rn.nextInt(8) + 1;
                            num3 = n3 * 10;

                            n4 = rn.nextInt(8) + 1;

                            num_1 = num1 + num2 + num3 + n4;

                            System.out.println("\n*****************************************************************");
                            System.out.println("\nPRUEBA DE CÓDIGO ALEATORIO DE SEGURIDAD");
                            System.out.println("\n*****************************************************************");
                            System.out.println("\nIngrese un número para adivinar el código de seguridad, debe tener 4 cifras ");

                            //se lee por primera vez el número para adivinar y se valida si tiene 4 cifras
                            System.out.print("AQUÍ: ");
                            num_i = rd.nextInt();
                            num = num_i;

                            while (num < 1000 || num > 9999) {

                                System.out.println("\n*****************************************************************");
                                System.out.println("\n¡Ups! has ingresado un número que no es de 4 cifras, porfavor ingrésalo de nuevo");

                                System.out.print("AQUÍ: ");

                                num_i = rd.nextInt();
                            }

                            //Ciclo que se ejecuta hasta que el jugador adivine el número
                            while (num_i != num_1) {

                                f = 0;
                                p = 0;
                                //variables para marcar los intentos y no repetir coincidencias 
                                u1 = 0;
                                u2 = 0;
                                u3 = 0;
                                u4 = 0;
                                //variables para evitar repetir famas 
                                uu1 = 0;
                                uu2 = 0;
                                uu3 = 0;
                                uu4 = 0;

                                //separamos el número ingresado 
                                nn4 = num_i % 10;
                                nn3 = (num_i / 10) % 10;
                                nn2 = (num_i / 100) % 10;
                                nn1 = num_i / 1000;

                                // VALIDACIÓN FAMAS Y PUNTOS
                                // PRIMERO FAMAS
                                // Millar (nn1)
                                if (nn1 == n1) {
                                    f++;
                                    //Cuando ambas variables están en 1 significa que se ha detectado una fama en una posición correcta, no se debe volver a usar
                                    u1 = 1;
                                    uu1 = 1;
                                }

                                // Centena (nn2)
                                if (nn2 == n2) {
                                    f++;
                                    //u evita que se cuenten puntos 
                                    u2 = 1;
                                    uu2 = 1;
                                }

                                // Decena (nn3)
                                if (nn3 == n3) {
                                    f++;
                                    u3 = 1;
                                    uu3 = 1;
                                }

                                // Unidad (nn4)
                                if (nn4 == n4) {
                                    f++;
                                    u4 = 1;
                                    uu4 = 1;
                                }

                                //PUNTOS
                                // nn1 (millar)
                                //Corroboramos que si se marcó uu antes no se puede volver a usar y no se marca un punto donde ya hubo una fama 
                                if (uu1 == 0) {
                                    //para contar puntos u debe estar en 0, es decir no haberse marcado
                                    if (nn1 == n2 && u2 == 0) {
                                        p++;
                                        u2 = 1;
                                        uu1 = 1;
                                    } else {
                                        if (nn1 == n3 && u3 == 0) {
                                            p++;
                                            u3 = 1;
                                            uu1 = 1;
                                        } else {
                                            if (nn1 == n4 && u4 == 0) {
                                                p++;
                                                u4 = 1;
                                                uu1 = 1;
                                            }
                                        }
                                    }
                                }

                                // nn2 (centena)
                                if (uu2 == 0) {
                                    if (nn2 == n1 && u1 == 0) {
                                        p++;
                                        u1 = 1;
                                        uu2 = 1;
                                    } else {
                                        if (nn2 == n3 && u3 == 0) {
                                            p++;
                                            u3 = 1;
                                            uu2 = 1;
                                        } else {
                                            if (nn2 == n4 && u4 == 0) {
                                                p++;
                                                u4 = 1;
                                                uu2 = 1;
                                            }
                                        }
                                    }
                                }

                                // nn3 (decena)
                                if (uu3 == 0) {
                                    if (nn3 == n1 && u1 == 0) {
                                        p++;
                                        u1 = 1;
                                        uu3 = 1;
                                    } else {
                                        if (nn3 == n2 && u2 == 0) {
                                            p++;
                                            u2 = 1;
                                            uu3 = 1;
                                        } else {
                                            if (nn3 == n4 && u4 == 0) {
                                                p++;
                                                u4 = 1;
                                                uu3 = 1;
                                            }
                                        }
                                    }
                                }

                                // nn4 (unidad)
                                if (uu4 == 0) {
                                    if (nn4 == n1 && u1 == 0) {
                                        p++;
                                        u1 = 1;
                                        uu4 = 1;
                                    } else {
                                        if (nn4 == n2 && u2 == 0) {
                                            p++;
                                            u2 = 1;
                                            uu4 = 1;
                                        } else {
                                            if (nn4 == n3 && u3 == 0) {
                                                p++;
                                                u3 = 1;
                                                uu4 = 1;
                                            }
                                        }
                                    }
                                }

                                System.out.println("\n*****************************************************************");
                                System.out.println("\nIntento " + in);

                                System.out.println("\nHas ingresado el número : " + num_i);

                                System.out.println("\nTu resultado fue:");

                                //Cuadro para determinar las famas y los puntos 
                                System.out.println("\nFamas: ");
                                switch (f) {
                                    case 1:
                                        System.out.print(" F ");
                                        break;

                                    case 2:
                                        System.out.print(" F F ");
                                        break;

                                    case 3:
                                        System.out.print(" F F F");
                                        break;
                                    default:
                                        System.out.print(" Ninguna Fama");
                                        break;
                                }
                                System.out.println("\nPuntos: ");
                                switch (p) {
                                    case 1:
                                        System.out.print(" * ");
                                        break;

                                    case 2:
                                        System.out.print(" * * ");
                                        break;

                                    case 3:
                                        System.out.print(" * * * ");
                                        break;

                                    case 4:
                                        System.out.print(" * * * *");
                                        break;
                                    default:
                                        System.out.print(" Ningún punto");
                                        break;
                                }

                                System.out.println("\n Ánimo, ¡sigue intentando!");

                                //Leemos nuevamente el número para adivinar y verificamos que tenga 4 cifras
                                System.out.println("\n*****************************************************************");
                                System.out.println("\nIngresa nuevamente un número de 4 cifras");
                                System.out.print("AQUÍ: ");
                                num_i = rd.nextInt();
                                num = num_i;

                                while (num < 1000 || num > 9999) {

                                    System.out.println("\n¡Ups! has ingresado un número que no es de 4 cifras, porfavor ingrésalo de nuevo");
                                    System.out.print("AQUÍ: ");
                                    num_i = rd.nextInt();
                                    num = num_i;

                                }
                                in = in + 1;
                            }

                            System.out.println("\n*****************************************************************");
                            System.out.println("\n¡Felicidades! has adivinado el número, el código era " + num_1);
                            if (in == 1) {
                                System.out.println("\nLo intentaste una vez");
                            } else {
                                System.out.println("\nLo intentaste " + in + " veces");
                            }

                            System.out.println("\n**************************************************************************************************************************");
                            System.out.println("\nResultados de la prueba de seguridad: ");

                            if (in >= 1 && in <= 3) {
                                System.out.println("El código que se generó es muy inseguro");

                            } else {
                                if (in >= 4 && in <= 6) {
                                    System.out.println("El código que se generó tiene una seguridad débil");

                                } else {
                                    if (in >= 7 && in <= 10) {
                                        System.out.println("El código que se generó tiene una seguridad moderada");

                                    } else {
                                        if (in >= 11 && in <= 20) {
                                            System.out.println("El código que se generó es seguro");

                                        } else {
                                            System.out.println("El código que se generó es muy seguro");

                                        }
                                    }
                                }
                            }
                            break;
                        case 3:
            
                            jug = 1;

                            System.out.println("\nSISTEMA DE CONTROL DE ACCESO MARGARITA");
                            System.out.println("\n¡Bienvenido a la margarita!");
                            System.out.println("\n***********************************************************************************************************************************");
                            System.out.println("\n Para recibir el acceso es necesario cumplir con un único requisito: ");
                            System.out.println("\n¡Ganar en el juego de la margarita!");
                            System.out.println("\n*******************************************************************");
                            System.out.println("*Para participar por el acceso es necesario contar con 2 jugadores*");
                            System.out.println("*******************************************************************");
                            System.out.println("\n\nEstas son las isntrucciones del juego: ");

                            System.out.println("\nINSTRUCCIONES");
                            System.out.println("\n1. Se coloca una ficha en cada pétalo de la margarita ");
                            System.out.println("(debes indicar el número de la casilla que quieres marcar)");
                            System.out.println("\n2. Por turno, cada jugador puede retirar una o dos fichas del tablero  ");
                            System.out.println("(se le preguntara si quiere marcar otra casilla luego de la primera, debe responder si o no),");
                            System.out.println("con la condición de que si son dos deben estar en pétalos contiguo (¡cada casilla es un pétalo!)");
                            System.out.println("\n3. Gana el jugador que se lleva la última ficha");

                            System.out.println("\n***********************************************************************************************************************************");

                            System.out.println("\n ¡Te presentamos el tablero de juego!");
                            System.out.println("\n\n         _______________________");
                            System.out.println("        |       |       |       |");
                            System.out.println("        |   1   |   2   |   3   |");
                            System.out.println(" _______|_______|_______|_______|_______");
                            System.out.println("|       |       |       |       |       |");
                            System.out.println("|   4   |   0   |   0   |   0   |   5   |");
                            System.out.println("|_______|_______|_______|_______|_______|");
                            System.out.println("|       |       |       |       |       |");
                            System.out.println("|   6   |   0   |   0   |   0   |   7   |");
                            System.out.println("|_______|_______|_______|_______|_______|");
                            System.out.println("        |       |       |       |");
                            System.out.println("        |   8   |   0   |   9   |");
                            System.out.println("        |_______|_______|_______|");

                            System.out.println("\n\nLos números representan las casillas de juego, cuando hayan seleccionado una casilla aparecerá un cero 0");

                            System.out.println("\n***********************************************************************************************************************************");
                            System.out.println("\n¡COMENCEMOS!");
                            System.out.println("\nPermanezca atento a las preguntas y a su turno, ¡mucha suerte!");

                            do {
                                turn = 0;
                                valid = 0;

                                // Guardamos el jugador que inicia este ciclo
                                int jugadorActual = jug;

                                while (turn < 2) {

                                    System.out.println("\n***********************************************************************************************************************************");
                                    // Mostrar de quién es el turno
                                    System.out.println("\nTURNO DEL JUGADOR " + jugadorActual);

                                    // Mensajes de recordatorio de reglas
                                    System.out.println("\nRecuerda que: ");
                                    System.out.println("\n1. debes indicar el número de la casilla que quieres marcar ");
                                    System.out.println("\n2. En tu turno puedes retirar una o dos fichas del tablero  ");
                                    System.out.println("\n3. Si decides retirar dos fichas deben estar en pétalos contiguos (¡cada casilla es un pétalo!)");
                                    System.out.println("\n3. Gana el jugador que se lleva la última ficha");

                                    // Imprime el tablero
                                    System.out.println("\n***********************************************************************************************************************************");

                                    System.out.println("\nTABLERO");
                                    System.out.println("\n\n         _______________________");
                                    System.out.println("        |       |       |       |");
                                    System.out.println("        |   " + c1 + "   |   " + c2 + "   |   " + c3 + "   |");
                                    System.out.println(" _______|_______|_______|_______|_______");
                                    System.out.println("|       |       |       |       |       |");
                                    System.out.println("|   " + c4 + "   |   0   |   0   |   0   |   " + c5 + "   |");
                                    System.out.println("|_______|_______|_______|_______|_______|");
                                    System.out.println("|       |       |       |       |       |");
                                    System.out.println("|   " + c6 + "   |   0   |   0   |   0   |   " + c7 + "   |");
                                    System.out.println("|_______|_______|_______|_______|_______|");
                                    System.out.println("        |       |       |       |");
                                    System.out.println("        |   " + c8 + "   |   0   |   " + c9 + "   |");
                                    System.out.println("        |_______|_______|_______|");

                                    System.out.println("\n\n***********************************************************************************************************************************");


                                    // Solicita la casilla
                                    System.out.print("\nSeleccione su casilla : ");
                                    jugp = rd.nextInt();

                                    // Valida que sea una casilla válida
                                    while (jugp < 1 || jugp > 9) {
                                        System.out.print("\nSeleccione correctamente su casilla : ");
                                        jugp = rd.nextInt();
                                    }

                                    // Valida que la casilla no esté vacía (ya seleccionada)
                                    while ((jugp == 1 && c1 == 0)
                                            || (jugp == 2 && c2 == 0)
                                            || (jugp == 3 && c3 == 0)
                                            || (jugp == 4 && c4 == 0)
                                            || (jugp == 5 && c5 == 0)
                                            || (jugp == 6 && c6 == 0)
                                            || (jugp == 7 && c7 == 0)
                                            || (jugp == 8 && c8 == 0)
                                            || (jugp == 9 && c9 == 0)) {

                                        System.out.print("\n¡Ups! ya esta casilla ha sido seleccionada, por favor selecciona nuevamente una casilla: ");
                                        jugp = rd.nextInt();
                                    }

                                    // Marca la casilla seleccionada
                                    switch (jugp) {
                                        case 1:
                                            c1 = 0;
                                            break;
                                        case 2:
                                            c2 = 0;
                                            break;
                                        case 3:
                                            c3 = 0;
                                            break;
                                        case 4:
                                            c4 = 0;
                                            break;
                                        case 5:
                                            c5 = 0;
                                            break;
                                        case 6:
                                            c6 = 0;
                                            break;
                                        case 7:
                                            c7 = 0;
                                            break;
                                        case 8:
                                            c8 = 0;
                                            break;
                                        case 9:
                                            c9 = 0;
                                            break;
                                    }

                                    // Se imprime el tablero actualizado
                                    System.out.println("\n***********************************************************************************************************************************");

                                    System.out.println("\nTABLERO");
                                    System.out.println("\n\n         _______________________");
                                    System.out.println("        |       |       |       |");
                                    System.out.println("        |   " + c1 + "   |   " + c2 + "   |   " + c3 + "   |");
                                    System.out.println(" _______|_______|_______|_______|_______");
                                    System.out.println("|       |       |       |       |       |");
                                    System.out.println("|   " + c4 + "   |   0   |   0   |   0   |   " + c5 + "   |");
                                    System.out.println("|_______|_______|_______|_______|_______|");
                                    System.out.println("|       |       |       |       |       |");
                                    System.out.println("|   " + c6 + "   |   0   |   0   |   0   |   " + c7 + "   |");
                                    System.out.println("|_______|_______|_______|_______|_______|");
                                    System.out.println("        |       |       |       |");
                                    System.out.println("        |   " + c8 + "   |   0   |   " + c9 + "   |");
                                    System.out.println("        |_______|_______|_______|");

                                    System.out.println("\n\n***********************************************************************************************************************************");



                                    // Si es la primera jugada del turno
                                    if (turn == 0) {
                                        valid = jugp; // Guardamos la primera casilla para validar la segunda

                                        // Cuando no hay casillas contiguas disponibles automáticamente le impide dar un segundo turno
                                        if ((valid == 1 && c4 == 0 && c2 == 0)
                                                || (valid == 2 && c1 == 0 && c3 == 0)
                                                || (valid == 3 && c2 == 0 && c5 == 0)
                                                || (valid == 4 && c6 == 0 && c1 == 0)
                                                || (valid == 5 && c3 == 0 && c7 == 0)
                                                || (valid == 6 && c8 == 0 && c4 == 0)
                                                || (valid == 7 && c9 == 0 && c5 == 0)
                                                || (valid == 8 && c6 == 0)
                                                || (valid == 9 && c7 == 0)) {

                                            System.out.println("\n¡Ups! no es posible hacer una segunda jugada");
                                            turn = 2; // Termina el turno
                                        } else {
                                            // Pregunta si quiere seleccionar otra casilla
                                            System.out.println("\n\nJugador " + jugadorActual + ", ¿desea seleccionar otra casilla? (si o no):");
                                            opcas = rd.next().toLowerCase();

                                            // Corrobora la respuesta del usuario
                                            while (!opcas.equals("si") && !opcas.equals("sí") && !opcas.equals("no")) {
                                                System.out.println("\n\nJugador " + jugadorActual + ", por favor responda según la indicación ");
                                                System.out.print("¿desea seleccionar otra casilla? (si o no): ");
                                                opcas = rd.next().toLowerCase();
                                            }

                                            if (opcas.equals("si") || opcas.equals("sí")) {
                                                turn = 1; // Segunda jugada permitida
                                            } else {
                                                turn = 2; // Termina el turno
                                            }
                                        }
                                    } else {
                                        turn = 2; // Segunda jugada completada, se termina el turno
                                    }

                                } // fin del while de turnos del jugador

                                // Alternar jugador para el próximo ciclo
                                if (jugadorActual == 1) {
                                    jug = 2;
                                } else {
                                    jug = 1;
                                }

                                // Guardamos el último jugador para saber quién ganó
                                ult = jugadorActual;

                            } while ((c1 + c2 + c3 + c4 + c5 + c6 + c7 + c8 + c9) != 0);

                            if (ult == 1) {
                                System.out.println("\n¡Felicidades jugador 2, has ganado!");
                                System.out.println("\nPor consecuente, el Jugador #2 ha recibido éxitosamente el acceso ");
                            } else {
                                System.out.println("\n¡Felicidades jugador 1, has ganado!");
                                System.out.println("\nPor consecuente, el Jugador #1 ha recibido éxitosamente el acceso ");
                            }

                            break;
                        case 0:
                            break;
                    }

                    break;

                // PROCESOS MATEMÁTICOS
                case 2:
                    System.out.println("*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*");
                    System.out.println("                    Procesos matemáticos ➕ ➖ ✖ ➗                       ");
                    System.out.println("*************************************************************************");
                    System.out.println("                   1.    Multiplicación Rusa ✖                           ");
                    System.out.println("                   2.    Clave de un número ***                           ");
                    System.out.println("                   3.    Funciones trigonométricas ➕➖✖➗                 ");
                    System.out.println("*************************************************************************");
                    System.out.println("                   0.    Volver ❌                                       ");
                    System.out.println("*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*");

                    System.out.print("\nSeleccione su juego: ");
                    opcJuego = rd.nextInt();

                    while (opcJuego < 0 || opcJuego > 3) {
                        System.out.println("\n¡Ups! Opción no válida.");
                        System.out.print("AQUÍ: ");
                        opcJuego = rd.nextInt();
                    }

                    switch (opcJuego) {
                        case 1:

                            System.out.println("\n--- Multiplicación Rusa ---");

                            multiplicador = 0;
                            multiplicando = 0;
                            System.out.print("\nIngrese porfavor el multiplicador: ");
                            multiplicador = rd.nextInt();

                            System.out.print("\nAquí ingrese el multiplicando: ");
                            multiplicando = rd.nextInt();

                            sumaParcial = 0;
                            m1 = multiplicador;
                            m2 = multiplicando;

                            System.out.println("\nAquí inicia el proceso:\n");
                            System.out.println(" Multiplicador | Multiplicando ");
                            System.out.println("---------------+----------------");

                            while (m1 >= 1) {

                                System.out.print("        " + m1 + "             " + m2);

                                if (m1 % 2 != 0) {
                                    sumaParcial = sumaParcial + m2;
                                    System.out.print(" <-- Se suma " + m2);
                                }
                                System.out.println();

                                m1 = m1 / 2;
                                m2 = m2 * 2;
                            }

                            System.out.println("-----------------------------");
                            System.out.println("✅ Resultado de la Multiplicación Rusa: " + sumaParcial);

                            break;
                        case 2:
                            System.out.println("\n--- Clave de un Número 🔐 ---");

                            System.out.print("\nIngrese por favor un número para descubrir su clave secreta: ");
                            numero = rd.nextInt();

                            // Si es negativo → clave -1
                            if (numero < 0) {
                                System.out.println("\nEl número es negativo, así que su clave es automáticamente: -1");
                            } else {

                                int tempNum = numero;
                                int digito;
                                int factor = 2;
                                int sumaDeResultados = 0;

                                System.out.println("\nDesglose del cálculo (de derecha a izquierda):\n");

                                while (tempNum > 0) {
                                    digito = tempNum % 10;

                                    int producto = digito * factor;
                                    System.out.println("  " + digito + " × " + factor + " = " + producto);

                                    sumaDeResultados += producto;
                                    factor++;
                                    tempNum /= 10;
                                }

                                int clave = sumaDeResultados % 10;

                                System.out.println("\n--------------------------------------");
                                System.out.println("Suma total de multiplicaciones: " + sumaDeResultados);
                                System.out.println("--------------------------------------");
                                System.out.println("Clave final del número: " + clave);
                            }

                            break;
                        case 3:
                            System.out.println("\n--- 3. Funciones Trigonométricas con Series de Taylor ---");
                            System.out.println("\n(Recuerda: este valor es una aproximación usando series de Taylor)");

                            double x = 0.0;
                            int maxTerminos = 0;

                            System.out.println("\nIngrese porfavor el valor de x: ");
                            x = rd.nextDouble();

                            System.out.println("\nAhora ingrese el máximo de terminos: ");
                            maxTerminos = rd.nextInt();

                            // CÁLCULO DE SENO
                            double sinX = 0.0;

                            for (int n = 0; n < maxTerminos; n++) {

                                double signo;
                                if (n % 2 == 0) {
                                    signo = 1.0;
                                } else {
                                    signo = -1.0;
                                }

                                int exponente = 2 * n + 1;
                                double potenciaX = 1.0;
                                int contP = 0;
                                for (contP = 0; contP < exponente; contP++) {
                                    potenciaX = potenciaX * x;
                                }

                                double factorial = 1.0;
                                int contadorFactorial = 1;

                                while (contadorFactorial <= exponente) {
                                    factorial = factorial * contadorFactorial;
                                    contadorFactorial = contadorFactorial + 1;
                                }

                                double termino = signo * potenciaX / factorial;
                                sinX = sinX + termino;

                            }

                            System.out.println("\nResultado de Seno(x) con " + maxTerminos + " términos: " + sinX);

                            // CÁLCULO DE COSENO
                            double cosX = 0.0;

                            for (int n = 0; n < maxTerminos; n++) {

                                double signo = (n % 2 == 0) ? 1.0 : -1.0;

                                int exponente2 = 2 * n;

                                // Cálculo de potencia x^exponente2
                                double potenciaX = 1.0;
                                for (int contP2 = 0; contP2 < exponente2; contP2++) {
                                    potenciaX = potenciaX * x;
                                }

                                // Cálculo del factorial (2n)!
                                double factorial = 1.0;
                                for (int k = 1; k <= exponente2; k++) {
                                    factorial = factorial * k;
                                }

                                double termino = signo * potenciaX / factorial;
                                cosX = cosX + termino;
                            }

                            System.out.println("\nResultado de Coseno(x) con " + maxTerminos + " términos: " + cosX);

                            // --- CÁLCULO DE OTRAS FUNCIONES ---
                            if (cosX != 0) {
                                double tanX = sinX / cosX;
                                System.out.println("\nResultado de Tangente(x): " + tanX);
                            } else {
                                System.out.println("\nTangente(x) es indefinida.");
                            }

                            if (sinX != 0) {
                                double cotX = cosX / sinX;
                                System.out.println("\nResultado de Cotangente(x): " + cotX);
                            } else {
                                System.out.println("\nCotangente(x) es indefinida.");
                            }

                            if (cosX != 0) {
                                double secX = 1.0 / cosX;
                                System.out.println("\nResultado de Secante(x): " + secX);
                            } else {
                                System.out.println("\nSecante(x) es indefinida.");
                            }

                            if (sinX != 0) {
                                double cscX = 1.0 / sinX;
                                System.out.println("\nResultado de Cosecante(x): " + cscX);
                            } else {
                                System.out.println("\nCosecante(x) es indefinida.");
                            }

                            break;
                        case 0:
                            break;
                    }
                    break;

                // BONUS
                case 3:
                    System.out.println("*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*");
                    System.out.println("                              BONUS ➕ ➖ ✖ ➗                            ");
                    System.out.println("*************************************************************************");
                    System.out.println("                   1.    Cálculo de PI ➕➖✖➗                           ");
                    System.out.println("                   2.    Conversión de sistemas numéricos                ");
                    System.out.println("*************************************************************************");
                    System.out.println("                   0.    Volver ❌                                       ");
                    System.out.println("*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*");

                    System.out.print("\nSeleccione su juego: ");
                    opcJuego = rd.nextInt();

                    while (opcJuego < 0 || opcJuego > 2) {
                        System.out.println("\n¡Ups! Opción no válida.");
                        System.out.print("AQUÍ: ");
                        opcJuego = rd.nextInt();
                    }

                    switch (opcJuego) {
                        case 1:
                            System.out.println("\n--- Aproximación de PI con Serie de Leibniz ---");

                            int n = 0;

                            System.out.print("\nIngrese la cantidad de términos a usar en la aproximación: ");
                            n = rd.nextInt();

                            double suma = 0.0;
                            int contador = 0;
                            int signo = 1;
                            double denominador = 1.0;

                            System.out.println("\nIniciando cálculo...\n");

                            while (contador < n) {

                                double termino = signo * (1.0 / denominador);
                                suma = suma + termino;

                                System.out.println("Término " + (contador + 1) + ": 1/" + (int) denominador
                                        + " con signo " + (signo == 1 ? "+" : "-"));

                                signo = signo * -1;
                                denominador = denominador + 2;
                                contador = contador + 1;
                            }

                            double pi = suma * 4;

                            System.out.println("\n---------------------------------------");
                            System.out.println("Aproximación de PI usando " + n + " términos: " + pi);
                            System.out.println("---------------------------------------");

                            break;
                        case 2:
                            System.out.println("Vamos a convertir un número hexadecimal a decimal.");

// Pedimos la cantidad de dígitos
                            System.out.print("¿Cuántos dígitos tiene tu número hexadecimal? ");
                            int digitos = rd.nextInt();
                            int decimal = 0;
                            String hexIngresado = ""; // para mostrar el número completo

                            System.out.println("\nEstimado usuario, debe ingresar los valores de izquiera a derecha para poder obtener su resultado");
// Leemos los dígitos de izquierda a derecha
                            for (int i = 0; i < digitos; i++) {
                                System.out.print("Ingresa el dígito #" + (i + 1) + " (0-9 o A-F): ");
                                String digito = rd.next().toUpperCase(); // asegurar mayúscula

                                // Validación simple
                                while (!digito.equals("0") && !digito.equals("1") && !digito.equals("2") && !digito.equals("3")
                                        && !digito.equals("4") && !digito.equals("5") && !digito.equals("6") && !digito.equals("7")
                                        && !digito.equals("8") && !digito.equals("9") && !digito.equals("A") && !digito.equals("B")
                                        && !digito.equals("C") && !digito.equals("D") && !digito.equals("E") && !digito.equals("F")) {

                                    System.out.print("¡Ups! Valor inválido. Ingresa nuevamente el dígito #" + (i + 1) + ": ");
                                    digito = rd.next().toUpperCase();
                                }

                                hexIngresado = hexIngresado + digito; // guarda el dígito ingresado 

                                int valor = 0;
                                switch (digito) {
                                    case "0":
                                        valor = 0;
                                        break;
                                    case "1":
                                        valor = 1;
                                        break;
                                    case "2":
                                        valor = 2;
                                        break;
                                    case "3":
                                        valor = 3;
                                        break;
                                    case "4":
                                        valor = 4;
                                        break;
                                    case "5":
                                        valor = 5;
                                        break;
                                    case "6":
                                        valor = 6;
                                        break;
                                    case "7":
                                        valor = 7;
                                        break;
                                    case "8":
                                        valor = 8;
                                        break;
                                    case "9":
                                        valor = 9;
                                        break;
                                    case "A":
                                        valor = 10;
                                        break;
                                    case "B":
                                        valor = 11;
                                        break;
                                    case "C":
                                        valor = 12;
                                        break;
                                    case "D":
                                        valor = 13;
                                        break;
                                    case "E":
                                        valor = 14;
                                        break;
                                    case "F":
                                        valor = 15;
                                        break;
                                }

                                // Multiplicamos por 16^(posición desde la derecha)
                                potencia = digitos - i - 1;
                                multiplicador = 1;
                                for (p = 0; p < potencia; p++) {
                                    multiplicador = multiplicador * 16;
                                }

                                decimal = decimal + valor * multiplicador;
                            }

                            // Mostramos ambos números
                            System.out.println("\nNúmero hexadecimal ingresado: " + hexIngresado);
                            System.out.println("Número decimal equivalente: " + decimal);
                            break;
                        case 0:
                            break;
                    }
                    break;

                case 0:
                    System.out.println("\n¡Gracias por jugar! 👋");
                    break;
            }

        }
    }

}
