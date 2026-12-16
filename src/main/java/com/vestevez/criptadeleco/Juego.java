package com.vestevez.criptadeleco;

import com.vestevez.criptadeleco.Habitacion.Direccion;
import com.vestevez.criptadeleco.Habitacion.TipoHabitacion;
import com.vestevez.criptadeleco.Objeto.TipoObjeto;

public class Juego {

    private static final String TEXTO_VICTORIA = "Empujas la trampilla y sales a la luz del día con el Amuleto del Eco entre las manos.\nAl tocarlo, un sonido grave y lejano,\ncomo de una campana bajo el agua, se extiende por las ruinas y se apaga poco a poco.\nLo has conseguido.";
    private static final String TEXTO_DERROTA = "La oscuridad de la cripta se cierra sobre ti.\nEl eco de tus pasos se apaga, y el Amuleto seguirá esperando a otro explorador.";
    private static final String TEXTO_SALIDA_SIN_AMULETO = "La trampilla está entreabierta y podrías salir...\npero sin el Amuleto del Eco, todo este descenso habrá sido en vano.\nTodavía estás a tiempo de volver a por él.";

    private Mundo mundo;
    private Jugador jugador;
    private boolean victoria;
    private boolean terminado;
    private Comandos comandos;

    public Juego() {
        mundo = new Mundo();
        this.jugador = new Jugador("Víctor", mundo.getHabitacionInicial());
        comandos = new Comandos(this);
    }

    public void jugar() {
        comandos.limpiarPantalla();
        mostrarIntroduccion();
        comandos.confirmarInicio();
        comandos.limpiarPantalla();
        jugador.getHabitacionActual().observar();
        do {
            comandos.analizarComando(comandos.leerComando());
        } while (!terminado);
        if (victoria) {
            mostrarPantallaVictoria();
        }
    }

    public void cmdIr(String d) {
        switch (d) {
            case "n":
                comprobarDireccion(Habitacion.Direccion.NORTE);
                break;
            case "s":
                comprobarDireccion(Habitacion.Direccion.SUR);
                break;
            case "e":
                comprobarDireccion(Habitacion.Direccion.ESTE);
                break;
            default:
                comprobarDireccion(Habitacion.Direccion.OESTE);
                break;
        }
    }

    private void comprobarDireccion(Habitacion.Direccion direccion) {
        if (jugador.getHabitacionActual().haySalida(direccion)) {
            if (jugador.mover(direccion)) {
                jugador.setTurnos(jugador.getTurnos() + 1);
                if (jugador.getHabitacionActual().getTipoHabitacion() == TipoHabitacion.GUARDIAN
                        && jugador.getHabitacionActual().getEnemigo() != null) {
                    cerrarCamaraGuardian();
                }
                comandos.limpiarPantalla();
                if (jugador.getHabitacionActual().getTipoHabitacion() == TipoHabitacion.SALIDA
                        && jugador.tieneObjetoPorTipo(TipoObjeto.TESORO)) {
                    this.terminado = true;
                    this.victoria = true;
                } else if (jugador.getHabitacionActual().getTipoHabitacion() == TipoHabitacion.SALIDA
                        && !jugador.tieneObjetoPorTipo(TipoObjeto.TESORO)) {
                    mostrarSalidaSinAmuleto();
                } else if (jugador.getHabitacionActual().isVisitada()) {
                    cambioHabitacion(jugador.getHabitacionActual());
                } else {
                    nuevaHabitacion(jugador.getHabitacionActual());
                    jugador.getHabitacionActual().marcarVisitada();
                }
            } else if (jugador.getHabitacionActual().puertaCerrada(direccion)) {
                System.out.println("La puerta está cerrada con llave.\n");
            }
        } else {
            System.out.println("No hay salida en esa dirección.\n");
        }
    }

    public void cmdDescribir() {
        System.out.println(jugador.getHabitacionActual().getDescripcion());
        System.out.println();
    }

    public void cmdObservar() {
        if (jugador.getHabitacionActual().getTipoHabitacion() == TipoHabitacion.OSCURA){

            if(jugador.tieneObjetoPorTipo(TipoObjeto.LUZ)) {
                    if (jugador.buscarEnInventarioPorTipo(TipoObjeto.LUZ).isEncendido()){
                        jugador.getHabitacionActual().observar();
                    }else{
                        System.out.println("Esta habitacion está demasiado oscura y es imposible ver nada,\nprueba usando antorcha.\n");
                    }
                }else{
                    System.out.println("Esta habitacion está demasiado oscura y es imposible ver nada,\nIntenta encontrar una antorcha, suelen estar cerca de la entrada.\n");
                }
        } else {
            jugador.getHabitacionActual().observar();
        }
    }

    public void cmdCoger(String objeto) {
        if (jugador.getHabitacionActual().buscarObjeto(objeto) != null) {
            if (jugador.coger(jugador.getHabitacionActual().buscarObjeto(objeto))) {
                if (jugador.getHabitacionActual().buscarObjeto(objeto).getTipo() == TipoObjeto.ARMA) {
                    System.out.println("Usa: " + Comandos.ANSI_YELLOW + "usar espada" + Comandos.ANSI_RESET + " para equipar el «arma» y aumentar tu daño de ataque.\n");
                }
                System.out.println("Has añadido " + Comandos.ANSI_YELLOW + objeto + Comandos.ANSI_RESET + " a tu inventario.\n");
                jugador.getHabitacionActual().quitarObjeto((jugador.getHabitacionActual().buscarObjeto(objeto)));
            } else if (jugador.invetarioLleno()) {
                System.out.println("Ya llevas 3 objetos. Tendrás que soltar algo primero.\n");
            }
        } else {
            System.out.println("Objeto no encontrado.\n");
        }
    }

    public void cmdSoltar(String objeto) {
        if (jugador.buscarEnInventario(objeto) != null) {
            jugador.getHabitacionActual().anadirObjeto(jugador.buscarEnInventario(objeto));
            if (jugador.buscarEnInventario(objeto).getTipo() == Objeto.TipoObjeto.ARMA){
                jugador.setDanio(jugador.getDanioBase());
            }
            jugador.soltar(objeto);
            System.out.println("Has dejado " + Comandos.ANSI_YELLOW + objeto + Comandos.ANSI_RESET + " en la habitación.\n");
        } else {
            System.out.println("Esta habitación esta a rebosar, no parece caber nada más aquí.\n");
        }
    }

    public void cmdUsar(String objeto) {
        if (jugador.buscarEnInventario(objeto) != null) {
            switch (jugador.buscarEnInventario(objeto).getTipo()) {
                case CONSUMIBLE:
                    jugador.curar(jugador.buscarEnInventario(objeto).getValor());
                    System.out.println("Usas " + Comandos.ANSI_YELLOW + jugador.buscarEnInventario(objeto).getNombre() + Comandos.ANSI_RESET + " y recuperas " + jugador.buscarEnInventario(objeto).getValor() + " de energía.\n");
                    jugador.soltar(objeto);
                    break;
                case MANUSCRITO:
                    System.out.println(jugador.buscarEnInventario(objeto).getDescripcion());
                    System.out.println();
                    break;
                case LUZ:
                    jugador.buscarEnInventario(objeto).setEncendido(!jugador.buscarEnInventario(objeto).isEncendido());
                    System.out.println((jugador.buscarEnInventario(objeto).isEncendido()) ? "Enciendes " + Comandos.ANSI_YELLOW + jugador.buscarEnInventario(objeto).getNombre() + Comandos.ANSI_RESET + ".\n" : "Apagas " + Comandos.ANSI_YELLOW + jugador.buscarEnInventario(objeto).getNombre() + Comandos.ANSI_RESET + ".\n");
                    break;
                case ARMA:
                    jugador.equiparArma(jugador.buscarEnInventario(objeto));
                    System.out.println("Equipas " + jugador.buscarEnInventario(objeto).getNombre() + ".\n");
                    break;
                case ARMADURA:
                    jugador.equiparArmadura(jugador.buscarEnInventario(objeto));
                    System.out.println("Te pones " + Comandos.ANSI_YELLOW + jugador.buscarEnInventario(objeto).getNombre() + Comandos.ANSI_YELLOW + ".\n");
                    break;
                case LLAVE:
                    System.out.println("La llave no se usa así: prueba con " + Comandos.ANSI_YELLOW + "«abrir norte»" + Comandos.ANSI_RESET + ".\n");
                    break;
                case TESORO:
                    System.out.println(Comandos.ANSI_YELLOW + jugador.buscarEnInventario(objeto).getNombre() + Comandos.ANSI_RESET + " no se usa directamente; llévalo contigo.\n");
                    break;
                default:
                    System.out.println("No puedes usar eso.\n");
                    break;
            }
        } else if(objeto.trim().toLowerCase().equals("llave")){
            System.out.println("La llave no se usa así: prueba con " + Comandos.ANSI_YELLOW + "«abrir norte»" + Comandos.ANSI_RESET + ".\n");
        }
            else {
            System.out.println("Objeto no encontrado.\n");
        }
    }

    public void cmdAbrir(Direccion direccion) {
        if (jugador.tieneObjeto(jugador.getHabitacionActual().getIdLlave(direccion))) {
            jugador.getHabitacionActual().setCerradura(direccion, false);
            jugador.soltar(jugador.getHabitacionActual().getIdLlave(direccion));
            System.out.println("¡La puerta se ha abierto!\n");
        } else if (jugador.getHabitacionActual().haySalida(direccion)
                && !jugador.getHabitacionActual().puertaCerradaEnDireccion(direccion)) {
            System.out.println("La puerta ya está abierta.\n");
        } else if (!jugador.getHabitacionActual().haySalida(direccion)) {
            System.out.println("No hay salida en esta dirección\n");
        } else {
            System.out.println("Es necesaria la «llave» correcta.\n");

        }
    }

    public void cmdAtacar() {
        String formato = "| %-65s|%n";
        String linea = "+------------------------------------------------------------------+";
        if (jugador.getHabitacionActual().getEnemigo() != null) {
            comandos.limpiarPantalla();
            System.out.println(linea);
            System.out.printf(formato,
                    (jugador.getHabitacionActual().getEnemigo().isAgresivo())
                            ? "El guardía es muy agresivo y ataca primero"
                            : "El guardián estaba distraído y atacas primero");
            do {
                System.out.print("\033[2J\033[H");
                System.out.println(linea);
                System.out.printf(formato,
                        "Energía " + jugador.getNombre() + ": " + jugador.getEnergia() + "/"
                                + jugador.getEnergiaMaxima());
                System.out.printf(formato, "Vida del guardián: " + jugador.getHabitacionActual().getEnemigo().getVida()
                        + "/" + jugador.getHabitacionActual().getEnemigo().getVidaMaxima());
                System.out.println(linea);
                System.out.println(jugador.getHabitacionActual().getEnemigo()
                        .recibirDanio(jugador.getDanio()));
                System.out.println(jugador.getHabitacionActual().getEnemigo().atacar(jugador));
                comandos.confirmarAtaque();
            } while (jugador.getHabitacionActual().getEnemigo().estaVivo() || !jugador.estaVivo());
            if (jugador.estaVivo()) {
                System.out.print("\033[2J\033[H");
                System.out.println();
                System.out.println("\n¡Enhorabuena, has derrotado al guardían de la cámara!");
                System.out.println("Parece que ha dejado " + Comandos.ANSI_YELLOW + "algo brillante" + Comandos.ANSI_RESET + " en la habitación.");
                abrirCamaraGuardian();
                jugador.getHabitacionActual().anadirObjeto(jugador.getHabitacionActual().getEnemigo().getBotin());
                jugador.getHabitacionActual().setEnemigo(null);
            } else {

            }
        } else {
            System.out.println("No parece haber enemigos cerca.\n");
        }
    }

    public void cmdInventario() {
        String linea = "+-----------------+-----------------+-----------------+";
        String formato = "| %-15s | %-15s | %-15s |%n";

        System.out.println();
        System.out.println(linea);
        System.out.printf(formato, "Espacio 1", "Espacio 2", "Espacio 3");
        System.out.println(linea);
        System.out.printf(formato, jugador.listarInventario()[0], jugador.listarInventario()[1], jugador.listarInventario()[2]);
        System.out.println(linea);
        System.out.println();
    }

    public void cmdEstado() {
        String formato = "| %-52s|%n";
        String linea = "+-----------------------------------------------------+";

        System.out.println();
        System.out.println(linea);
        System.out.printf(formato, "Habitación actual: " + jugador.getHabitacionActual().getNombre());
        System.out.printf(formato, "Energía: " + jugador.getEnergia() + "/" + jugador.getEnergiaMaxima());
        System.out.printf(formato, "Magia: " + jugador.getMagia() + "/" + jugador.getMagiaMaxima());
        System.out.printf(formato, "Daño: " + jugador.getDanio());
        System.out.println(linea);
        System.out.printf("|%22sInventario%21s|%n", "", "");
        cmdInventario();
        System.out.println();
    }

    public void cmdAyuda() {
        String linea = "+--------------------------------+--------------+--------------------------------------------------------------------+";
        String formato = "| %-30s | %-12s | %-66s |%n";

        System.out.println();
        System.out.println(linea);
        System.out.printf(formato, "Comando", "Atajo", "Qué hace");
        System.out.println(linea);
        System.out.printf(formato, "ir norte / sur / este / oeste", "n, s, e, o", "Mueve al jugador si hay salida y no está cerrada.");
        System.out.printf(formato, "describir", "d", "Vuelve a mostrar la descripción completa de la habitación.");
        System.out.printf(formato, "observar", "", "Observa detenidamente el entorno y los objetos disponibles.");
        System.out.printf(formato, "coger <objeto>", "", "Pasa un objeto de la habitación al inventario (máx. 3).");
        System.out.printf(formato, "soltar <objeto>", "", "Deja un objeto del inventario en la habitación.");
        System.out.printf(formato, "usar <objeto>", "", "Equipar armas, usar consumibles o leer manuscritos.");
        System.out.printf(formato, "abrir <dirección>", "", "Abre una puerta cerrada si se lleva la llave adecuada.");
        System.out.printf(formato, "atacar", "", "Inicia el combate con el enemigo presente.");
        System.out.printf(formato, "inventario", "i", "Muestra el inventario del jugador.");
        System.out.printf(formato, "estado", "", "Muestra la vida, energía y daño actual.");
        System.out.printf(formato, "ayuda", "?", "Lista de comandos disponibles.");
        System.out.printf(formato, "limpiar", "l", "Limpia el texto de la pantalla.");
        System.out.printf(formato, "salir", "", "Termina la partida y cierra el juego.");
        System.out.println(linea);
        System.out.println();
    }

    public void comprobarFin() {
    }

    public void nuevaHabitacion(Habitacion habitacion) {
        String linea = "+------------------------------------------------------------------+";
        String formato = "| %-65s|%n";
        System.out.println(linea);
        System.out.printf(formato, "Nueva habitación descubierta: " + habitacion.getNombre());
        System.out.println(linea);
        System.out.println(habitacion.getDescripcion());
        System.out.println();
    }

    public void cambioHabitacion(Habitacion habitacion) {
        String linea = "+------------------------------------------------------------------+";
        String formato = "| %-65s|%n";
        System.out.println(linea);
        System.out.printf(formato, habitacion.getNombre());
        System.out.println(linea);
        System.out.println();
    }

    public void mostrarIntroduccion() {
        String linea = "+------------------------------------------------------------------+";
        String formato = "| %-65s|%n";
        System.out.println(linea);
        System.out.printf(formato, "La cripta del eco perdido");
        System.out.println(linea);
        System.out.printf(formato, "Bajo la abadía en ruinas duerme una cripta sellada, y en ella,");
        System.out.printf(formato, "el Amuleto del Eco. Has descendido a buscarlo... y la puerta de ");
        System.out.printf(formato, "piedra se ha cerrado tras de ti.");
        System.out.printf(formato, "Encuentra el Amuleto y sal por la escalera de salida.");
        System.out.printf(formato, "Solo puedes llevar 3 objetos a la vez, así que elige bien.");
        System.out.printf(formato, "Escribe «ayuda» si no sabes qué hacer.");
        System.out.println(linea);
    }

    public void cerrarCamaraGuardian() {
        for (Habitacion hab : mundo.getTodas()) {
            if (hab.getTipoHabitacion() == TipoHabitacion.GUARDIAN) {
                hab.setCerradura(Habitacion.Direccion.NORTE, true);
                hab.setCerradura(Habitacion.Direccion.SUR, true);
                hab.setCerradura(Habitacion.Direccion.ESTE, true);
                hab.setCerradura(Habitacion.Direccion.OESTE, true);
                break;
            }
        }
    }

    public void abrirCamaraGuardian() {
        for (Habitacion hab : mundo.getTodas()) {
            if (hab.getTipoHabitacion() == TipoHabitacion.GUARDIAN) {
                hab.setCerradura(Habitacion.Direccion.NORTE, false);
                hab.setCerradura(Habitacion.Direccion.SUR, false);
                hab.setCerradura(Habitacion.Direccion.ESTE, false);
                hab.setCerradura(Habitacion.Direccion.OESTE, false);
            }
        }
    }

    private void mostrarPantallaVictoria() {
        nuevaHabitacion(jugador.getHabitacionActual());
        System.out.println();
        System.out.println(TEXTO_VICTORIA);
        comandos.confirmarFin();
    }

    private void mostrarSalidaSinAmuleto() {
        nuevaHabitacion(jugador.getHabitacionActual());
        System.out.println();
        System.out.println(TEXTO_SALIDA_SIN_AMULETO);
        comandos.confirmarTextoSinAmuleto();
    }

    private void mostrarPantallaDerrota() {
        System.out.println();
        System.out.println(TEXTO_DERROTA);
        comandos.confirmarFin();
    }
}
