package com.vestevez.criptadeleco;

import java.util.Scanner;

import com.vestevez.criptadeleco.Habitacion.Direccion;

public class Comandos {
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_CYAN_BRIGHT = "\u001B[96m";
    private Scanner scanner = new Scanner(System.in);
    private Juego juego;

    public Comandos(Juego juego) {
        this.juego = juego;
    }

    public String leerComando() {
        String cmd;
        System.out.print(ANSI_CYAN_BRIGHT + "> ");
        cmd = scanner.nextLine();
        System.out.print(ANSI_RESET);
        return cmd;
    }

    public void confirmarInicio() {
        System.out.println();
        System.out.println("Cuando estés listo, pulsa " + ANSI_YELLOW + "Enter" + ANSI_RESET + " para iniciar la partida.");
        scanner.nextLine();
    }

    public void confirmarAtaque() {
        System.out.println();
        System.out.println("Pulsa " + ANSI_YELLOW + "Enter" + ANSI_RESET + " para volver a atacar.");
        scanner.nextLine();
    }

    public void confirmarFin() {
        System.out.println();
        System.out.println("Enhorabuena guerrero, pulsa " + ANSI_YELLOW + "Enter" + ANSI_RESET + " para salir.");
        scanner.nextLine();
    }

    public boolean confirmarSalir(){
        System.out.println("\n¿Quieres cerrar el juego? s/n");
        if (scanner.nextLine().trim().toLowerCase().equals("s")){
            return true;
        }else{
            return false;
        }
    }

    public void confirmarTextoSinAmuleto() {
        System.out.println();
        System.out.println("Debes volver a por el amuleto, pulsa " + ANSI_YELLOW + "Enter" + ANSI_RESET + " para continuar.");
        scanner.nextLine();

    }

    public void limpiarPantalla() {
        System.out.print("\033[2J\033[H");
    }

    public void analizarComando(String comando) {
        comando = comando.toLowerCase();
        comando = comando.trim();
        String[] partes = comando.split(" ", 2);
        switch (partes[0]) {
            case "ir":
                if (partes.length > 1) {
                    switch (partes[1]) {
                        case "norte":
                            juego.cmdIr("n");
                            break;
                        case "n":
                            juego.cmdIr("n");
                            break;
                        case "sur":
                            juego.cmdIr("s");
                            break;
                        case "s":
                            juego.cmdIr("s");
                            break;
                        case "este":
                            juego.cmdIr("e");
                            break;
                        case "e":
                            juego.cmdIr("e");
                            break;
                        case "oeste":
                            juego.cmdIr("o");
                            break;
                        case "o":
                            juego.cmdIr("o");
                            break;
                        default:
                            System.out.println("Dirección no reconocida, debe ser " + ANSI_YELLOW + "(norte, sur, este o oeste)\n" + ANSI_RESET);
                            break;
                    }
                }else{
                    System.out.println("Dirección no reconocida, debe ser " + ANSI_YELLOW + "(norte, sur, este o oeste)\n" + ANSI_RESET);
                }
                break;
            case "n":
                juego.cmdIr("n");
                break;
            case "s":
                juego.cmdIr("s");
                break;
            case "e":
                juego.cmdIr("e");
                break;
            case "o":
                juego.cmdIr("o");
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
                            "Es necesario indicar en qué direccion está la puerta que quieres abrir.\nEjemplos:\nabrir norte\nabrir s\n");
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
                if (confirmarSalir()){
                    System.exit(0);
                }
                break;
            default:
                System.out.println(
                        "Comando no reconocido, escribe " + ANSI_YELLOW + "«ayuda»" + ANSI_RESET +  " para mostrar la lista de comandos disponibles.\n");
                break;
        }
    }

}
