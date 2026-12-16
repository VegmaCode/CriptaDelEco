package com.vestevez.criptadeleco;

import com.vestevez.criptadeleco.Habitacion.Direccion;
import com.vestevez.criptadeleco.Habitacion.TipoHabitacion;
import com.vestevez.criptadeleco.Objeto.TipoObjeto;

public class Juego {

    private static final String TEXTO_VICTORIA = "Empujas la trampilla y sales a la luz del día con el Amuleto del Eco entre las manos.\nAl tocarlo, un sonido grave y lejano,\ncomo de una campana bajo el agua, se extiende por las ruinas y se apaga poco a poco.\nLo has conseguido.";
    private static final String TEXTO_DERROTA = "Has perdido toda tu " + Comandos.ANSI_YELLOW + "«energía vital»" + Comandos.ANSI_RESET + ".\nLa oscuridad de la cripta se cierra sobre ti.\nEl eco de tus pasos se apaga, y el Amuleto seguirá esperando a otro explorador.\n\nEquiparse un " +Comandos.ANSI_YELLOW + "«arma»" + Comandos.ANSI_RESET + " hubiese sido de gran ayuda.\n";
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

    /**
     * Bucle principal del juego.
     * Muestra una introducción y lee en bucle los distintos comandos introducidos por el jugador
     * hasta que el jugador muere o consigue terminar el juego.
     * 
     */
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

    /**
     * Mueve al jugador en la dirección recibida, comprobando si hay salida, 
     * el estado de las puertas y en caso de alcanzar la habitación de SALIDA
     * si el jugador porta el objeto TESORO para finalizar la partida.
     * 
     * @param direccion Dirección en la que se quiere avanzar
     */
    public void cmdIr(Direccion direccion) {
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
                comprobarSiPuedeAbrir(direccion);
            }
        } else {
            System.out.println("No hay salida en esa dirección.\n");
        }
    }

    /**
     * Muestra una descripción completa de la habitación actual.
     * 
     */
    public void cmdDescribir() {
        System.out.println(jugador.getHabitacionActual().getDescripcion());
        System.out.println();
    }

    /**
     * Muestra una descripción completa, objetos y enemigos de la habitación, comprueba el tipo
     * de habitación y en caso de ser OSCURA, informa al usuario de la necesidad de portar 
     * un objeto tipo LUZ encendido.
     * 
     */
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

    /**
     * Recibe el nombre de un objeto y comprueba si este existe en la habitación actual, en caso de existir
     * y si el inventario todavía tiene espacio, lo añade al inventario
     * En caso de un objeto de tipo ARMA, informa al jugador la necesidad de equiparlo.
     * 
     * @param objeto Nombre del objeto
     */
    public void cmdCoger(String objeto) {
        if (jugador.getHabitacionActual().buscarObjeto(objeto) != null) {
            if (jugador.coger(jugador.getHabitacionActual().buscarObjeto(objeto))) {
                if (jugador.getHabitacionActual().buscarObjeto(objeto).getTipo() == TipoObjeto.ARMA) {
                    System.out.println("\nUsa: " + Comandos.ANSI_YELLOW + "«usar espada»" + Comandos.ANSI_RESET + " para equipar el «arma» y aumentar tu daño de ataque.");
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

    /**
     * Recibe el nombre de un objeto y comprueba si este existe en el inventario, en caso de existir
     * lo devuelve a la habitación.
     * En caso de alcanzar el límite de objetos de la habitación, informa al usuario.
     * 
     * @param objeto Nombre del objeto
     */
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

    /**
     * Permite utilizar un objeto presente en el inventario del jugador realizando diferentes
     * acciones en función del tipo de objeto.
     * 
     * @param objeto Nombre del objeto
     */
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
                    System.out.println((jugador.buscarEnInventario(objeto).isEncendido()) ? "Enciendes " + Comandos.ANSI_YELLOW + jugador.buscarEnInventario(objeto).getNombre().toLowerCase() + Comandos.ANSI_RESET + ".\n" : "Apagas " + Comandos.ANSI_YELLOW + jugador.buscarEnInventario(objeto).getNombre().toLowerCase() + Comandos.ANSI_RESET + ".\n");
                    break;
                case ARMA:
                    jugador.equiparArma(jugador.buscarEnInventario(objeto));
                    System.out.println("Equipas " + jugador.buscarEnInventario(objeto).getNombre() + ".\n");
                    break;
                case ARMADURA:
                    //jugador.equiparArmadura(jugador.buscarEnInventario(objeto));
                    //Pendiente de implementar en futuras versiones del juego.
                    System.out.println("Te pones " + Comandos.ANSI_YELLOW + jugador.buscarEnInventario(objeto).getNombre() + Comandos.ANSI_YELLOW + ".\n");
                    break;
                case LLAVE:
                    System.out.println("La llave no se usa así: prueba con " + Comandos.ANSI_YELLOW + "abrir «direccion»" + Comandos.ANSI_RESET + ".\n");
                    break;
                case TESORO:
                    System.out.println(Comandos.ANSI_YELLOW + jugador.buscarEnInventario(objeto).getNombre() + Comandos.ANSI_RESET + " no se usa directamente; llévalo contigo.\n");
                    break;
                default:
                    System.out.println("No puedes usar eso.\n");
                    break;
            }
        } else if(objeto.trim().toLowerCase().equals("llave")){
            System.out.println("La llave no se usa así: prueba con " + Comandos.ANSI_YELLOW + "abrir «direccion»" + Comandos.ANSI_RESET + ".\n");
        }
            else {
            System.out.println("Objeto no encontrado.\n");
        }
    }

    /**
     * Comprueba el estado de la cerradura en la dirección que recibe y en caso de estar cerrada
     * comprueba si el usuario porta el objeto LLAVE con el id equivalente a la puerta.
     * 
     * @param direccion Dirección de la cerradura a abrir
     * @return (Si se pudo abrir cerradura -> true)
     */
    public boolean cmdAbrir(Direccion direccion) {
        if (jugador.tieneObjeto(jugador.getHabitacionActual().getIdLlave(direccion))) {
            jugador.getHabitacionActual().setCerradura(direccion, false);
            jugador.soltar(jugador.getHabitacionActual().getIdLlave(direccion));
            System.out.println("¡La puerta se ha abierto!\n");
            return true;
        } else if (jugador.getHabitacionActual().haySalida(direccion)
                && !jugador.getHabitacionActual().puertaCerrada(direccion)) {
            System.out.println("La puerta ya está abierta.\n");
            return true;
        } else if (!jugador.getHabitacionActual().haySalida(direccion)) {
            System.out.println("No hay salida en esta dirección\n");
            return false;
        } else {
            System.out.println("Es necesaria la " + Comandos.ANSI_YELLOW + "«llave»" + Comandos.ANSI_RESET + " correcta.\n");
            return false;
        }
    }

    /**
     * Inicia la pantalla de ataque contra un enemigo en caso de existir.
     * Se ejecuta un bucle donde jugador y enemigo atacan y reciben daño en funcion 
     * de las estadísticas de cada uno, hasta que uno de ellos pierde la vida.
     * 
     */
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
            } while (jugador.getHabitacionActual().getEnemigo().estaVivo() && jugador.estaVivo());
            if (jugador.estaVivo()) {
                System.out.print("\033[2J\033[H");
                System.out.println();
                System.out.println("\n¡Enhorabuena, has derrotado al guardían de la cámara!");
                System.out.println("Parece que ha dejado " + Comandos.ANSI_YELLOW + "algo brillante" + Comandos.ANSI_RESET + " en la habitación.");
                abrirCamaraGuardian();
                jugador.getHabitacionActual().anadirObjeto(jugador.getHabitacionActual().getEnemigo().getBotin());
                jugador.getHabitacionActual().setEnemigo(null);
            } else {
                mostrarPantallaDerrota();
            }
        } else {
            System.out.println("No parece haber enemigos cerca.\n");
        }
    }

    /**
     * Muestra una tabla con cada uno de los objetos presentes en el inventario
     * del jugador.
     * 
     */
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

    /**
     * Muestra una tabla con las estadísticas de vida, magia, energia e inventario del jugador.
     * 
     */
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

    /**
     * Muestra una tabla de ayuda con atajos y descripcion de los comandos disponibles.
     * 
     */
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

    /**
     * Muestra el nombre y descripción de la habitación que recibe.
     * (Se usa en habitaciones NO visitadas)
     * 
     * @param habitacion Habitación a mostrar
     */
    public void nuevaHabitacion(Habitacion habitacion) {
        String linea = "+------------------------------------------------------------------+";
        String formato = "| %-65s|%n";
        System.out.println(linea);
        System.out.printf(formato, "Nueva habitación descubierta: " + habitacion.getNombre());
        System.out.println(linea);
        System.out.println(habitacion.getDescripcion());
        System.out.println();
    }

    /**
     * Muestra el nombre y descripción corta de la habitación que recibe.
     * (Se usa en habitaciones ya visitadas)
     * 
     * @param habitacion Habitación a mostrar
     */
    public void cambioHabitacion(Habitacion habitacion) {
        String linea = "+------------------------------------------------------------------+";
        String formato = "| %-65s|%n";
        System.out.println(linea);
        System.out.printf(formato, habitacion.getNombre());
        System.out.println(linea);
        System.out.println();
    }

    /**
     * Imprime por pantalla una breve introducción a la historia del juego y un mensaje de ayuda para
     * el jugador.
     * 
     */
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

    /**
     * Recorre la lista que contiene todas las habitaciones del Mundo y en las que sean
     * de tipo GUARDIAN cierra todas las salidas.
     * 
     */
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

    /**
     * Recorre la lista que contiene todas las habitaciones del Mundo y en las que sean
     * de tipo GUARDIAN abre todas las salidas.
     * 
     */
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

    /**
     * Muestra un texto de victoria cuando se alcanza el objetivo final del juego.
     * 
     */
    private void mostrarPantallaVictoria() {
        nuevaHabitacion(jugador.getHabitacionActual());
        System.out.println();
        System.out.println(TEXTO_VICTORIA);
        comandos.confirmarVictoria();
    }

    /**
     * Muestra un texto de información cuando se alcanza la sala final del juego sin
     * reunir los requisitos para obtener la victoria.
     * 
     */
    private void mostrarSalidaSinAmuleto() {
        nuevaHabitacion(jugador.getHabitacionActual());
        System.out.println();
        System.out.println(TEXTO_SALIDA_SIN_AMULETO);
        comandos.confirmarTextoSinAmuleto();
    }

    /**
     * Muestra un texto de información y ayuda cuando el jugador es derrotado
     * contra un enemigo.
     * 
     */
    private void mostrarPantallaDerrota() {
        System.out.print("\033[2J\033[H");
        System.out.println(TEXTO_DERROTA);
        comandos.confirmarDerrota();
        System.exit(0);
    }

    /**
     * En caso de una salida cerrada, si el jugador porta un objeto de tipo LLAVE
     * le da la opción de intentar abrir dicha salida pidiendo confirmación.
     * 
     */
    private void comprobarSiPuedeAbrir(Direccion direccion){
        if (jugador.tieneObjetoPorTipo(TipoObjeto.LLAVE)){
            System.out.println("\nLa puerta está cerrada.\n¿Quieres usar la " + Comandos.ANSI_YELLOW + "«llave»" + Comandos.ANSI_RESET + " de tu inventario? s/n");
            if (Comandos.leerInput().equals("s")){
                if (cmdAbrir(direccion)){
                    cmdIr(direccion);
                }
            }
        }else if (jugador.getHabitacionActual().getEnemigo() != null) {
            System.out.println("\nEl " + Comandos.ANSI_YELLOW + "«guardián»" + Comandos.ANSI_RESET + " bloquea el paso.\n");
        }else{
            System.out.println("\nLa puerta está cerrada.\nDebes encontrar la " + Comandos.ANSI_YELLOW + "«llave»" + Comandos.ANSI_RESET + " correcta.\n");
        }
    }
}
