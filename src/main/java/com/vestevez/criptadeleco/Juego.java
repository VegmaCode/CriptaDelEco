package com.vestevez.criptadeleco;

import com.vestevez.criptadeleco.Habitacion.Direccion;
import com.vestevez.criptadeleco.Habitacion.TipoHabitacion;

public class Juego {

    private static final String TEXTO_VICTORIA = "Empujas la trampilla y sales a la luz del día con el Amuleto del "
            + "Eco entre las manos. Al tocarlo, un sonido grave y lejano, como "
            + "de una campana bajo el agua, se extiende por las ruinas y se "
            + "apaga poco a poco. Lo has conseguido.";

    private static final String TEXTO_DERROTA = "La oscuridad de la cripta se cierra sobre ti. El eco de tus pasos "
            + "se apaga, y el Amuleto seguirá esperando a otro explorador.";

    private static final String TEXTO_SALIDA_SIN_AMULETO = "La trampilla está entreabierta y podrías salir... pero sin el "
            + "Amuleto del Eco, todo este descenso habrá sido en vano. "
            + "Todavía estás a tiempo de volver a por él.";

    private Mundo mundo;
    private Jugador jugador;
    private Comandos comandos;
    private boolean terminado;
    private boolean victoria;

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
        // nuevaHabitacion(mundo.getHabitacionInicial());
        do {
            comandos.analizarComando(comandos.leerComando());
        } while (!terminado);
        // mostrar introduccion e historia
        // mostrar jugador.habitacionActual.describir()
        // mientras no terminado:
        // linea = leerLinea("¿Qué haces? ")
        // comando = analizador.analizar(linea)
        // ejecutar(comando)
        // comprobarFin()
        // si victoria: mostrar desenlace + puntuacion
        // si no: mostrar mensaje de derrota o despedida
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
                if (jugador.getHabitacionActual().getId().equals("camara_guardian")
                        && jugador.getHabitacionActual().getEnemigo().estaVivo()) {
                    cerrarCamaraGuardian();
                }
                comandos.limpiarPantalla();
                if (jugador.getHabitacionActual().isVisitada()) {
                    cambioHabitacion(jugador.getHabitacionActual());
                } else {
                    nuevaHabitacion(jugador.getHabitacionActual());
                    jugador.getHabitacionActual().marcarVisitada();
                }
            } else if (jugador.getHabitacionActual().puertaCerrada(direccion)) {
                System.out.println("La puerta está cerrada con llave.");
            }
        } else {
            System.out.println("No hay salida en esa dirección.");
        }
    }

    public void cmdDescribir(String parametro) {
        parametro = parametro.trim().toLowerCase();
        if (parametro.equals("h") || parametro.equals("habitacion")){
            System.out.println(jugador.getHabitacionActual().getDescripcion());
        }else if (jugador.buscarEnInventario(parametro) != null) {
            System.out.println(jugador.buscarEnInventario(parametro).getDescripcion());
            System.out.println();
        }else{
            System.out.println("Objeto no encontrado.\n");
        }
    }

    public void cmdObservar() {
        if (jugador.getHabitacionActual().getTipoHabitacion() == TipoHabitacion.OSCURA
                && jugador.buscarEnInventario("antorcha") == null) {
            System.out.println(
                    "Esta habitacion está demasiado oscura y es imposible ver nada,\nes necesaria alguna fuente de luz.\n");
        } else {
            jugador.getHabitacionActual().observar();
        }
    }

    public void cmdCoger(String objeto) {
        if (jugador.getHabitacionActual().buscarObjeto(objeto) != null) {
            if (jugador.coger(jugador.getHabitacionActual().buscarObjeto(objeto))) {
                System.out.println("Has añadido " + objeto + " a tu inventario.\n");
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
            jugador.soltar(objeto);
            System.out.println("Has dejado " + objeto + " en la habitación.\n");
        } else {
            System.out.println("Esta habitación esta a rebosar, no parece caber nada más aquí.\n");
        }
    }

    public void cmdUsar(String objeto) {

    }

    public void cmdExaminar(String objeto) {
    }

    public void cmdAbrir(Direccion direccion) {
        if (jugador.tieneObjeto(jugador.getHabitacionActual().getIdLlave(direccion))){
                jugador.getHabitacionActual().setCerradura(direccion, false);
                System.out.println("¡La puerta se ha abierto!\n");
        }else{
            System.out.println("Es necesaria la «llave» correcta.\n");
        }
    }

    public void cmdAtacar() {
        String formato = "| %-65s|%n";
        String linea = "+------------------------------------------------------------------+";
        if (jugador.getHabitacionActual().getEnemigo() != null) {
            comandos.limpiarPantalla();
            System.out.printf(formato,
                    (jugador.getHabitacionActual().getEnemigo().isAgresivo())
                            ? "El guardía es muy agresivo y ataca primero"
                            : "El guardián estaba distraído y atacas primero");
            do {
                System.out.println(linea);
                System.out.printf(formato,
                        "Energía " + jugador.getNombre() + ": " + jugador.getEnergia() + "/"
                                + jugador.getEnergiaMaxima());
                System.out.printf(formato, "Vida del guardián: " + jugador.getHabitacionActual().getEnemigo().getVida()
                        + "/" + jugador.getHabitacionActual().getEnemigo().getVidaMaxima());
                System.out.println(linea);
                System.out.println(jugador.getHabitacionActual().getEnemigo().recibirDanio((jugador.tieneObjeto("espada")) ? 35 : 10, null));
                System.out.println(jugador.getHabitacionActual().getEnemigo().atacar(jugador));
                comandos.confirmarAtaque();
            } while (jugador.getHabitacionActual().getEnemigo().estaVivo() || !jugador.estaVivo());
            if (jugador.estaVivo()) {
                System.out.println("\n¡Enhorabuena, has derrotado al guardían de la cámara!");
                System.out.println("Parece que se le ha caído algo brillante.");
                abrirCamaraGuardian();
                jugador.getHabitacionActual().anadirObjeto(jugador.getHabitacionActual().getEnemigo().getBotin());
                jugador.getHabitacionActual().setEnemigo(null);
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
        System.out.printf(formato, jugador.listarInventario()[0], jugador.listarInventario()[1],
                jugador.listarInventario()[2]);
        System.out.println(linea);
    }

    public void cmdEstado() {
        String formato = "| %-52s|%n";
        String linea = "+-----------------------------------------------------+";

        System.out.println();
        System.out.println(linea);
        System.out.printf(formato, "Habitación actual: " + jugador.getHabitacionActual().getNombre());
        System.out.printf(formato, "Energía: " + jugador.getEnergia() + "/" + jugador.getEnergiaMaxima());
        System.out.printf(formato, "Magia: " + jugador.getMagia() + "/" + jugador.getMagiaMaxima());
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
        System.out.printf(formato, "ir norte / sur / este / oeste", "n, s, e, o",
                "Mueve al jugador si hay salida, no está cerrada y (si es oscura)");
        System.out.printf(formato, "", "", "lleva la linterna");
        System.out.printf(formato, "describir", "d", "Vuelve a mostrar la descripción completa de la habitación");
        System.out.printf(formato, "observar", "o", "Observa detenidamente el entorno y lo describe");
        System.out.printf(formato, "coger <objeto>", "", "Pasa un objeto de la habitación al inventario (máx. 3)");
        System.out.printf(formato, "soltar <objeto>", "", "Deja un objeto del inventario en la habitación");
        System.out.printf(formato, "usar <objeto>", "", "Llama al método usar() del objeto");
        System.out.printf(formato, "abrir <dirección>", "", "Abre una puerta cerrada si se lleva la llave adecuada");
        System.out.printf(formato, "atacar", "", "Inicia o continúa el combate con el enemigo presente");
        System.out.printf(formato, "inventario / estado", "i", "Muestra objetos llevados / vida y energía");
        System.out.printf(formato, "ayuda / salir", "", "Lista de comandos / termina la partida");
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
            if (hab.getId().equals("camara_guardian")) {
                hab.setCerradura(Habitacion.Direccion.OESTE, true);
                break;
            }
        }
    }

    public void abrirCamaraGuardian() {
        for (Habitacion hab : mundo.getTodas()) {
            if (hab.getId().equals("camara_guardian")) {
                hab.setCerradura(Habitacion.Direccion.OESTE, false);
                break;
            }
        }
    }

}
