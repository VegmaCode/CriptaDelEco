package com.vestevez.criptadeleco;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.vestevez.criptadeleco.Objeto.TipoObjeto;

public class Jugador {
    private String nombre;
    private Habitacion habitacionActual;
    private List<Objeto> inventario;
    private int capacidadInventario;
    private int danio;
    private int danioBase;
    private int energia;
    private int energiaMaxima;
    private int magia;
    private int magiaMaxima;
    private Objeto armaEquipada;
    private Objeto armaduraEquipada;
    private int puntuacion;
    private int turnos;

    public Jugador(String nombre, Habitacion habitacionActual) {
        setNombre(nombre);
        this.habitacionActual = habitacionActual;
        this.capacidadInventario = 3;
        this.danioBase = 10;
        this.danio = 10;
        this.energia = 100;
        this.energiaMaxima = 100;
        this.magia = 100;
        this.magiaMaxima = 100;
        this.puntuacion = 0;
        this.turnos = 0;
        this.inventario = new ArrayList<>(capacidadInventario);
    }

    // ########################
    // - Getters -
    // ########################

    public String getNombre() {
        return nombre;
    }

    public int getEnergia() {
        return energia;
    }

    public int getEnergiaMaxima() {
        return energiaMaxima;
    }

    public int getMagia() {
        return magia;
    }

    public int getMagiaMaxima() {
        return magiaMaxima;
    }

    public Objeto getArmaEquipada() {
        return armaEquipada;
    }

    public Objeto getArmaduraEquipada() {
        return armaduraEquipada;
    }

    public Habitacion getHabitacionActual() {
        return habitacionActual;
    }

    public List<Objeto> getInventario() {
        return inventario;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public int getTurnos() {
        return turnos;
    }

    public int getDanio() {
        return danio;
    }

    public int getDanioBase() {
        return danioBase;
    }

    // ########################
    // - Setters -
    // ########################

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.equals("")) {
            this.nombre = nombre.trim();
        } else {
            this.nombre = "Kaelen";
        }
    }

    public void setHabitacionActual(Habitacion habitacionActual) {
        this.habitacionActual = habitacionActual;
    }

    public void setTurnos(int turnos) {
        this.turnos = turnos;
    }

    public void setDanio(int danio) {
        this.danio = danio;
    }

    // ########################
    // - Movimiento -
    // ########################

    /**
     * Recibe una dirección y comprueba si hay salida y el estado de la cerradura en la 
     * habitación actual en la dirección indicada.
     * 
     * @param direccion Dirección en la que se quiere avanzar
     * @return (En caso de salida abierta -> true)
     */
    public boolean mover(Habitacion.Direccion direccion) {
        if (this.habitacionActual.getSalida(direccion) == null || habitacionActual.puertaCerrada(direccion)) {
            return false;
        } else {
            this.habitacionActual = habitacionActual.getSalida(direccion);
            return true;
        }
    }

    // ########################
    // - Inventario y equipo -
    // ########################

    /**
     * Recibe un objeto y si hay espacio disponible lo añade al inventario del jugador
     * 
     * @param objeto Objeto a añadir
     * @return (Si el objeto se añade al inventario -> true)
     */
    public boolean coger(Objeto objeto) {
        if (invetarioLleno() ) {
            return false;
        } else {
            inventario.add(objeto);
            return true;
        }
    }

    /**
     * Recibe un objeto y lo retira del inventario del jugador.
     * En caso de soltar un ARMA devuelve del daño base al jugador.
     * 
     * @param objeto Objeto a añadir
     * @return (Si el objeto se añade al inventario -> true)
     */
    public Objeto soltar(String id) {
        if (inventario != null) {
            for (int i = 0; i < inventario.size(); i++) {
                if (inventario.get(i).getId().equals(id)) {
                    Objeto item = inventario.get(i);
                    inventario.remove(i);
                    if (item.getTipo() == Objeto.TipoObjeto.ARMA) {
                        this.armaEquipada = null;
                    }
                    return item;
                }
            }
        }
        return null;
    }

    /**
     * Recibe el id de un objeto y comprueba si está presente en el inventario del jugador.
     * 
     * @param id id del objeto a buscar
     * @return (Si objeto presente -> true)
     */
    public boolean tieneObjeto(String id) {
        if (inventario != null) {
            for (int i = 0; i < inventario.size(); i++) {
                if (inventario.get(i).getId().equals(id)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Recibe el Tipo de un objeto y comprueba si está presente en el inventario del jugador.
     * 
     * @param tipo Tipo del objeto a buscar
     * @return (Si objeto presente -> true)
     */
    public boolean tieneObjetoPorTipo(TipoObjeto tipo){
        if (inventario != null){
            for (Objeto objeto : inventario) {
                if (objeto.getTipo() == tipo){
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Recibe el nombre de un objeto y comprueba si está presente en el inventario del jugador.
     * 
     * @param nombre Nombre del objeto a buscar
     * @return (Si objeto presente -> true)
     */
    public Objeto buscarEnInventario(String nombre) {
        if (inventario != null) {
            for (int i = 0; i < inventario.size(); i++) {
                if (inventario.get(i).getId().equals(nombre)) {
                    return inventario.get(i);
                }
            }
        }
        return null;
    }

    /**
     * Recibe el Tipo de un objeto y comprueba si está presente en el inventario del jugador.
     * 
     * @param tipo Tipo del objeto a buscar
     * @return (Si objeto presente -> true)
     */
    public Objeto buscarEnInventarioPorTipo(TipoObjeto tipo) {
        if (inventario != null) {
            for (int i = 0; i < inventario.size(); i++) {
                if (inventario.get(i).getTipo() == tipo) {
                    return inventario.get(i);
                }
            }
        }
        return null;
    }

    /**
     * Recorre el inventario y devuelve en un array el nombre de los objetos presentes
     * 
     * @return Objetos presentes en el inventario
     */
    public String[] listarInventario() {
        String[] items = new String[3];
        Arrays.fill(items, "Vacío");

        if (inventario != null) {
            for (int i = 0; i < inventario.size(); i++) {
                Objeto item = inventario.get(i);
                if (item != null) {
                    items[i] = item.getNombre();
                }
            }
        }
        return items;
    }

    /**
     * Comprueba si el inventario a alcanzado su tamaño máximo 
     * según capacidadInventario
     * 
     * @return (Si inventario lleno -> true)
     */
    public boolean invetarioLleno() {
        if (inventario.size() >= capacidadInventario) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Modifica el daño del jugador según el objeto que recibe
     * 
     * @param objeto Arma a equipar
     */
    public void equiparArma(Objeto objeto) {
        setDanio(objeto.getValor());
    }

    /**
     * Pendiente de implementar en un futuro.
     * Recibe un objeto, comprueba si está presente en el inventario y la guarda en armaduraEquipada.
     * 
     * @param objeto Armadura a equipar
     */
    public void equiparArmadura(Objeto objeto) {
        if (getArmaduraEquipada() != null) {
            for (int i = 0; i < inventario.size(); i++) {
                if (this.inventario.get(i).getTipo() == Objeto.TipoObjeto.ARMADURA) {
                    this.armaduraEquipada = this.inventario.get(i);
                }
            }
        }
    }

    // ########################
    // - Vida, Energia, Magia -
    // ########################

    /**
     * Recibe una cantidad de daño de un enemigo, comprueba si
     * el jugador porta una armadura para reducir el daño.
     * 
     * @param cantidad
     */
    public void recibirDanio(int cantidad) {
        if (getArmaduraEquipada() != null) {
            cantidad -= getArmaduraEquipada().getValor();
        }
        if (this.energia < cantidad) {
            energia = 0;
        } else {
            this.energia -= cantidad;
        }
        danioRecibido(cantidad);
    }

    /**
     * Se usa como getter público para el parámetro que recibe.
     * 
     * @param cantidad Cantidad que recibe
     * @return Cantidad que devuelve
     */
    public int danioRecibido(int cantidad){
        return cantidad;
    }

    /**
     * Modifica la energía del jugador en función del parámetro que recibe
     * 
     * @param cantidad Energia a restaurar
     */
    public void curar(int cantidad) {
        if ((energia + cantidad) > energiaMaxima) {
            energia = energiaMaxima;
        } else {
            energia += cantidad;
        }
    }

    /**
     * Modifica la magia del jugador en función del parámetro que recibe
     * 
     * @param cantidad Magia a restaurar
     */
    public void recuperarMagia(int cantidad) {
        if ((magia + cantidad) > magiaMaxima) {
            magia = magiaMaxima;
        } else {
            magia += cantidad;
        }
    }

    /**
     * Comprueba la cantidad de magia disponible y si es suficiente, resta la cantidad de magia 
     * recibida.
     * 
     * @param cantidad Magia a consumir
     * @return (Si magia suficiente -> true)
     */
    public boolean gastarMagia(int cantidad) {
        if ((cantidad) > magia) {
            return false;
        } else {
            magia -= cantidad;
            return true;
        }
    }

    /**
     * Comprueba la cantidad de energía del jugador.
     * 
     * @return (Si energía mayor que 0 -> true)
     */
    public boolean estaVivo(){
            return (energia <= 0) ? false : true;
    }
}
