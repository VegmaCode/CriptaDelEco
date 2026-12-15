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

    public boolean coger(Objeto objeto) {
        if (invetarioLleno() ) {
            return false;
        } else {
            inventario.add(objeto);
            return true;
        }
    }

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

    public boolean invetarioLleno() {
        if (inventario.size() >= 3) {
            return true;
        } else {
            return false;
        }
    }

    public void equiparArma(Objeto objeto) {
        setDanio(objeto.getValor());
    }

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

    public void recibirDanio(int cantidad) {
        if (getArmaduraEquipada() != null) {
            cantidad -= getArmaduraEquipada().getValor();
        }
        if (this.energia < cantidad) {
            System.out.println("\n" + this.nombre + ", te has quedado sin energía vital.\n");
            System.out.println("\nPulsa enter para salir.");
            System.exit(0);
        } else {
            this.energia -= cantidad;
        }
        danioRecibido(cantidad);
    }

    public int danioRecibido(int cantidad){
        return cantidad;
    }

    public void curar(int cantidad) {
        if ((energia + cantidad) > energiaMaxima) {
            energia = energiaMaxima;
        } else {
            energia += cantidad;
        }
    }

    public void recuperarMagia(int cantidad) {
        if ((magia + cantidad) > magiaMaxima) {
            magia = magiaMaxima;
        } else {
            magia += cantidad;
        }
    }

    public boolean gastarMagia(int cantidad) {
        if ((cantidad) > magia) {
            return false;
        } else {
            magia -= cantidad;
            return true;
        }
    }

    public boolean estaVivo(){
            return (energia > 0) ? true : false;
    }
}
