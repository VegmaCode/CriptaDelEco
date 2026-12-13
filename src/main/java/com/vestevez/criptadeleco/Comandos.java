package com.vestevez.criptadeleco;
import java.util.Scanner;

public class Comandos {
    private Scanner scanner = new Scanner(System.in);
    private Juego juego;

    public Comandos(Juego juego) {
        this.juego = juego;
    }

    public String leerComando() {
        return scanner.nextLine();
    }

    public void confirmarInicio() {
        System.out.println();
        System.out.println("Cuando estés listo, pulsa Enter para iniciar la partida");
        scanner.nextLine();
    }
    public void confirmarAtaque() {
        System.out.println();
        System.out.println("Pulsa enter para volver a atacar");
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
                            System.out.println("Dirección no reconocida, debe ser (norte, sur, este o oeste)\n");
                            break;
                    }
                }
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
            case "o":
                juego.cmdObservar();
                break;
            case "coger":
                if (partes.length > 1) {
                    juego.cmdCoger(partes[1].trim().toLowerCase());
                }else{
                    System.out.println("Objeto no encontrado\n");
                }
                break;
            case "soltar":
                if (partes.length > 1) {
                    juego.cmdSoltar(partes[1].trim().toLowerCase());
                }else{
                    System.out.println("Objeto no encontrado\n");
                }
                break;
            case "abrir":
                switch (partes[1]) {
                    case "norte":
                        // Abrir norte
                        break;
                    case "sur":
                        // Abrir sur
                        break;
                    case "este":
                        // Abrir este
                        break;
                    case "oeste":
                        // Abrir oeste
                    default:
                        
                        break;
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
            case "salir":
                 System.exit(0);
                break;
            default:
                System.out.println(
                        "Comando no reconocido, escribe 'ayuda' para mostrar la lista de comandos disponibles.\n");
                break;
        }
    }

}
