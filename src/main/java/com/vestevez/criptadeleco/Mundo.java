package com.vestevez.criptadeleco;

import java.util.List;

import com.vestevez.criptadeleco.Habitacion.Direccion;

import java.util.ArrayList;

public class Mundo {
        private Habitacion habitacionInicial;
        private Habitacion habitacionMeta;
        private List<Habitacion> todas = new ArrayList<>(8);;

        public Mundo() {
                Construir();
        }

        public List<Habitacion> getTodas() {
                return this.todas;
        }

        public void Construir() {
                // Creo los objetos:
                Objeto antorcha = new Objeto(
                                "antorcha",
                                "Antorcha",
                                "Una antorcha de madera resinosa",
                                Objeto.TipoObjeto.LUZ,
                                0,
                                true,
                                1);

                Objeto llave_1 = new Objeto(
                                "llave_1",
                                "Llave",
                                "Un trozo de hierro viejo y corroído por la humedad.\nAún conserva un tenue grabado religioso en su empuñadura.",
                                Objeto.TipoObjeto.LLAVE,
                                0,
                                true,
                                1);

                Objeto carta = new Objeto(
                                "carta",
                                "Carta",
                                "La carta está rasgada y manchada de sangre seca.\nLa tinta se ha corrido, pero aún se alcanza a leer:\n«...solo el hierro... de la capilla... ... al oeste galería... quebrará la coraza del eterno...»",
                                Objeto.TipoObjeto.MANUSCRITO,
                                0,
                                false,
                                -1);

                Objeto llave_2 = new Objeto(
                                "llave_2",
                                "Llave",
                                "Una llave pesada de bronce, con el ojo en forma de lágrima y restos de verdín en los dientes.\nDebe abrir alguna puerta importante de la cripta.",
                                Objeto.TipoObjeto.LLAVE,
                                0,
                                true,
                                -1);

                Objeto espada = new Objeto(
                                "espada", 
                                "Espada",
                                "Una espada corta de hoja ancha, sin adornos pero bien afilada.\nLa empuñadura está envuelta en cuero gastado.\nEquípala en tu inventario antes de pelear.",
                                Objeto.TipoObjeto.ARMA,
                                35,
                                true,
                                -1);

                Objeto amuleto = new Objeto(
                                "amuleto", 
                                "Amuleto",
                                "El Amuleto del Eco.\nUna piedra azulada engarzada en plata que vibra débilmente, como si guardara un sonido a punto de escapar.\nEs lo que has venido a buscar: llévalo hasta la salida.",
                                Objeto.TipoObjeto.TESORO,
                                50,
                                true,
                                -1);

                Objeto elixir = new Objeto(
                                "elixir", 
                                "Elixir",
                                "Un frasco pequeño de líquido dorado que brilla con luz propia.\nSolo mirarlo ya reconforta. Debe restaurar por completo a quien lo beba.",
                                Objeto.TipoObjeto.CONSUMIBLE,
                                100,
                                true,
                                1);

                // HABITACIONES
                Habitacion entrada = new Habitacion(
                                "entrada", "Entrada de la Cripta",
                                "Una escalera de piedra desciende hasta esta antecámara húmeda.\nTras de ti, la puerta de piedra se ha cerrado con un golpe sordo y no parece que vaya a abrirse desde dentro.\nEl aire huele a tierra mojada y a cera vieja.\nEn un nicho de la pared hay un soporte para antorchas.\n",
                                "La antecámara de entrada.\nLa puerta de piedra sigue cerrada tras de ti.",
                                Habitacion.TipoHabitacion.NORMAL);
                this.todas.add(entrada);

                Habitacion celda = new Habitacion(
                                "celda", "Celda del Monje",
                                "Una celda estrecha con un catre de paja podrida y una mesa de madera carcomida.\nAlguien vivió aquí abajo, vigilando la cripta, y dejó sus cosas ordenadas como si pensara volver.\nSobre la mesa se ve un manuscrito.\n",
                                "La celda del monje que vigilaba la cripta.",
                                Habitacion.TipoHabitacion.NORMAL);
                this.todas.add(celda);

                Habitacion almacen = new Habitacion(
                                "almacen", "Almacén Oscuro",
                                "Estanterías combadas se pierden en la oscuridad, cargadas de ánforas rotas y sacos deshechos.\nSin una luz encendida es imposible distinguir qué hay entre los escombros.\n",
                                "El almacén, entre estanterías y escombros.\n",
                                Habitacion.TipoHabitacion.OSCURA);
                this.todas.add(almacen);

                Habitacion galeria = new Habitacion(
                                "galeria", "Galería Central",
                                "Una galería amplia con columnas bajas y el techo abovedado.\nEs el cruce de caminos de la cripta: los pasillos parten en\nvarias direcciones y el eco de tus pasos tarda en apagarse.\nAl " + Comandos.ANSI_YELLOW + "norte" + Comandos.ANSI_RESET + ", una puerta de bronce con el ojo en forma de lágrima cierra el paso.\nAl " + Comandos.ANSI_YELLOW + "oeste" + Comandos.ANSI_RESET + ", una reja de hierro bloquea el paso hacia un recinto donde aún duermen plegarias olvidadas.\nAl " + Comandos.ANSI_YELLOW + "este"  + Comandos.ANSI_RESET +  ", un aura de muerte pura te hiela la sangre; cruzar ese umbral parece una sentencia escrita en hueso.",
                                "La galería central, cruce de caminos de la cripta.",
                                Habitacion.TipoHabitacion.NORMAL);
                this.todas.add(galeria);

                Habitacion capilla = new Habitacion(
                                "capilla",
                                "Capilla en Ruinas",
                                "Una capilla pequeña y sorprendentemente serena.\nUn rayo de luz cae desde una grieta del techo sobre el altar de piedra,\ny el aire aquí parece más limpio.\nDescansar un momento en este lugar reconforta.",
                                "La capilla en ruinas, bañada por un rayo de luz.",
                                Habitacion.TipoHabitacion.NORMAL);
                this.todas.add(capilla);

                Habitacion camaraGuardian = new Habitacion(
                                "camara_guardian", "Cámara del Guardián",
                                "Una cámara circular con el suelo cubierto de polvo intacto,\nsalvo por unas huellas enormes que van y vienen sin rumbo.\nEn el centro, una figura de piedra de dos metros se alza inmóvil...\nhasta que entras.",
                                "La cámara circular del Guardián.",
                                Habitacion.TipoHabitacion.GUARDIAN);
                this.todas.add(camaraGuardian);

                Habitacion camaraAmuleto = new Habitacion(
                                "camara_amuleto", "Cámara del Amuleto",
                                "Una sala pequeña y silenciosa, con las paredes cubiertas de relieves que \nrepresentan olas y campanas.\nEn el centro, sobre un pedestal de piedra negra,\ndescansa aquello que has venido a buscar.",
                                "La cámara del Amuleto, con su pedestal de piedra negra.",
                                Habitacion.TipoHabitacion.TESORO);
                this.todas.add(camaraAmuleto);

                Habitacion escalera = new Habitacion(
                                "escalera", "Escalera de Salida",
                                "Una escalera estrecha asciende hacia una trampilla entreabierta.\nPor la rendija se cuela la luz del día y un aire fresco que sabe a libertad.",
                                "La escalera que sube hacia la trampilla y la luz del día.\nPero antes de salir deberías encontrar lo que has venido buscando.",
                                Habitacion.TipoHabitacion.SALIDA);
                this.todas.add(escalera);

                Enemigo guardian = new Enemigo(
                                "Guardián de la Cripta",
                                "Una figura de piedra de dos metros, con los rasgos borrados por los siglos\ny unas manos capaces de aplastar un yelmo.\nSus ojos, dos huecos oscuros, se apartan de la luz como si les doliera.",
                                100,
                                20,
                                true,
                                false,
                                "antorcha",
                                llave_2);

                // COLOCAR CADA OBJETO EN UNA HABITACIÓN
                entrada.anadirObjeto(antorcha);
                celda.anadirObjeto(carta);
                almacen.anadirObjeto(llave_1);
                galeria.anadirObjeto(elixir);
                capilla.anadirObjeto(espada);
                camaraGuardian.setEnemigo(guardian);
                camaraAmuleto.anadirObjeto(amuleto);

                // CREAR CONEXIONES ENTRE HABITACIONES:
                entrada.conectar(Habitacion.Direccion.NORTE, almacen);
                almacen.conectar(Habitacion.Direccion.OESTE, celda);
                almacen.conectar(Habitacion.Direccion.NORTE, galeria);
                galeria.conectar(Habitacion.Direccion.ESTE, camaraGuardian);
                galeria.conectar(Habitacion.Direccion.OESTE, capilla);
                galeria.conectar(Habitacion.Direccion.NORTE, camaraAmuleto);
                camaraAmuleto.conectar(Habitacion.Direccion.NORTE, escalera);

                // AJUSTAR CERRADURAS DE LAS HABITACIONES
                galeria.setCerradura(Direccion.NORTE, true);
                galeria.setIdLlave(Direccion.NORTE, "llave_2");
                galeria.setCerradura(Direccion.OESTE, true);
                galeria.setIdLlave(Direccion.OESTE, "llave_1");

                habitacionInicial = entrada;
                habitacionMeta = escalera;
        }

        public Habitacion getHabitacionInicial() {
                return habitacionInicial;
        }

        public Habitacion getHabitacionMeta() {
                return habitacionMeta;
        }
}
