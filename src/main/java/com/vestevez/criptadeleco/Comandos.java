package com.vestevez.criptadeleco;

import java.util.Scanner;
import com.vestevez.criptadeleco.Habitacion.Direccion;

public class Comandos {
    //Colores para los textos del juego:
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_CYAN_BRIGHT = "\u001B[96m";
    
    private Scanner scanner = new Scanner(System.in);
    private static Scanner p_scn = new Scanner(System.in);
    private Juego juego;

    public Comandos(Juego juego) {
        this.juego = juego;
    }

    /**
     * Lee un input de un usuario, mostrando una estética de consola cmd 
     * con el texto en azul.
     * 
     * @return Texto introducido por el usuario
     */
    public String leerComando() {
        String cmd;
        System.out.print(ANSI_CYAN_BRIGHT + "> ");
        cmd = scanner.nextLine();
        System.out.print(ANSI_RESET);
        return cmd;
    }

    /**
     * Lee un input de un usuario, mostrando una estética de consola cmd 
     * con el texto en azul. (Método estático)
     * 
     * @return Texto introducido por el usuario
     */
    public static String leerInput() {
        String cmd;
        System.out.print(ANSI_CYAN_BRIGHT + "> ");
        cmd = p_scn.nextLine();
        System.out.print(ANSI_RESET);
        return cmd;
    }

    /**
     * Muestra un texto de confirmación y espera un input del usuario.
     * (Uso en el inicio del juego)
     */
    public void confirmarInicio() {
        System.out.println();
        System.out.println(
                "Cuando estés listo, pulsa " + ANSI_YELLOW + "Enter" + ANSI_RESET + " para iniciar la partida.");
        scanner.nextLine();
    }

    /**
     * Muestra un texto de confirmación y espera un input del usuario.
     * (Uso durante el combate)
     */
    public void confirmarAtaque() {
        System.out.println();
        System.out.println("Pulsa " + ANSI_YELLOW + "Enter" + ANSI_RESET + " para volver a atacar.");
        scanner.nextLine();
    }

    /**
     * Muestra un texto de confirmación y espera un input del usuario.
     * (Uso tras completar el juego)
     */
    public void confirmarVictoria() {
        System.out.println();
        System.out.println("Enhorabuena guerrero, pulsa " + ANSI_YELLOW + "Enter" + ANSI_RESET + " para salir.");
        scanner.nextLine();
    }

    /**
     * Muestra un texto de confirmación y espera un input del usuario.
     * (Uso en caso de derrota)
     */
    public void confirmarDerrota() {
        System.out.println();
        System.out.println("Más suerte la próxima vez, pulsa " + ANSI_YELLOW + "Enter" + ANSI_RESET + " para salir.");
        scanner.nextLine();
    }

    /**
     * Muestra un texto de confirmación y espera un input del usuario.
     * (Uso en caso de salida del juego)
     */
    public boolean confirmarSalir() {
        System.out.println("\n¿Quieres cerrar el juego? s/n");
        if (scanner.nextLine().trim().toLowerCase().equals("s")) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Muestra un texto de confirmación y espera un input del usuario.
     * (Uso en caso de llegada a habitación FINAL sin TESORO)
     */
    public void confirmarTextoSinAmuleto() {
        System.out.println();
        System.out.println(
                "Debes volver a por el amuleto, pulsa " + ANSI_YELLOW + "Enter" + ANSI_RESET + " para continuar.");
        scanner.nextLine();

    }

    /**
     * Imprime por pantalla un código ASCI para limpiar el texto de la consola.
     */
    public void limpiarPantalla() {
        System.out.print("\033[2J\033[H");
    }

    /**
     * Recibe un string, elimina espacios y lo pasa a minúsculas y en función de
     * su contenido llama a las diferentes funciones del juego o muestra mensajes 
     * de advertencia o error.
     * 
     * @param comando Comando introducido por el usuario.
     */
    public void analizarComando(String comando) {
        comando = comando.toLowerCase();
        comando = comando.trim();
        String[] partes = comando.split(" ", 2);
        switch (partes[0]) {
            case "ir":
                if (partes.length > 1) {
                    switch (partes[1]) {
                        case "norte":
                            juego.cmdIr(Direccion.NORTE);
                            break;
                        case "n":
                            juego.cmdIr(Direccion.NORTE);
                            break;
                        case "sur":
                            juego.cmdIr(Direccion.SUR);
                            break;
                        case "s":
                            juego.cmdIr(Direccion.SUR);
                            break;
                        case "este":
                            juego.cmdIr(Direccion.ESTE);
                            break;
                        case "e":
                            juego.cmdIr(Direccion.ESTE);
                            break;
                        case "oeste":
                            juego.cmdIr(Direccion.OESTE);
                            break;
                        case "o":
                            juego.cmdIr(Direccion.OESTE);
                            break;
                        default:
                            System.out.println("Dirección no reconocida, debe ser " + ANSI_YELLOW
                                    + "(norte, sur, este o oeste)\n" + ANSI_RESET);
                            break;
                    }
                } else {
                    System.out.println("Dirección no reconocida, debe ser " + ANSI_YELLOW
                            + "(norte, sur, este o oeste)\n" + ANSI_RESET);
                }
                break;
            case "n":
                juego.cmdIr(Direccion.NORTE);
                break;
            case "s":
                juego.cmdIr(Direccion.SUR);
                break;
            case "e":
                juego.cmdIr(Direccion.ESTE);
                break;
            case "o":
                juego.cmdIr(Direccion.OESTE);
                break;
            case "describir":
                juego.cmdDescribir();
                break;
            case "d":
                juego.cmdDescribir();
                break;
            case "observar":
                juego.cmdObservar();
                break;
            case "coger":
                if (partes.length > 1) {
                    juego.cmdCoger(partes[1].trim().toLowerCase());
                } else {
                    System.out.println("Debes escribir: " + ANSI_YELLOW + "coger + «objeto».\n" + ANSI_RESET);
                }
                break;
            case "soltar":
                if (partes.length > 1) {
                    juego.cmdSoltar(partes[1].trim().toLowerCase());
                } else {
                    System.out.println("Debes escribir: " + ANSI_YELLOW + "soltar + «objeto».\n" + ANSI_RESET);
                }
                break;
            case "usar":
                if (partes.length > 1) {
                    juego.cmdUsar(partes[1].trim().toLowerCase());
                } else {
                    System.out.println("Debes usar: " + ANSI_YELLOW + "usar + «objeto».\n" + ANSI_RESET);
                }
                break;

            case "abrir":
                if (partes.length > 1) {
                    switch (partes[1]) {
                        case "norte":
                            juego.cmdAbrir(Direccion.NORTE);
                            break;
                        case "n":
                            juego.cmdAbrir(Direccion.NORTE);
                            break;
                        case "sur":
                            juego.cmdAbrir(Direccion.SUR);
                            break;
                        case "s":
                            juego.cmdAbrir(Direccion.SUR);
                            break;
                        case "este":
                            juego.cmdAbrir(Direccion.ESTE);
                            break;
                        case "e":
                            juego.cmdAbrir(Direccion.ESTE);
                            break;
                        case "oeste":
                            juego.cmdAbrir(Direccion.OESTE);
                            break;
                        case "o":
                            juego.cmdAbrir(Direccion.OESTE);
                            break;
                        default:
                            break;
                    }
                } else {
                    System.out.println(
                            "Es necesario indicar en qué direccion está la puerta que quieres abrir.\nEjemplo:\n"+ ANSI_YELLOW + "«abrir norte»" + ANSI_RESET + "o" + ANSI_YELLOW + "«abrir n»" + ANSI_RESET + ".\n");
                }
                break;
            case "atacar":
                juego.cmdAtacar();
                break;
            case "inventario":
                juego.cmdInventario();
                break;
            case "i":
                juego.cmdInventario();
                break;
            case "estado":
                juego.cmdEstado();
                break;
            case "ayuda":
                juego.cmdAyuda();
                break;
            case "?":
                juego.cmdAyuda();
                break;
            case "limpiar":
                limpiarPantalla();
                break;
            case "l":
                limpiarPantalla();
                break;
            case "salir":
                if (confirmarSalir()) {
                    System.exit(0);
                }
                break;
            default:
                System.out.println(
                        "Comando no reconocido, escribe " + ANSI_YELLOW + "«ayuda»" + ANSI_RESET
                                + " para mostrar la lista de comandos disponibles.\n");
                break;
        }
    }

}
