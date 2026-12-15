package com.vestevez.criptadeleco;

import java.util.List;
import java.util.ArrayList;

public class Habitacion {
    private String id;
    private String nombre;
    private String descripcion;
    private String descripcionCorta;
    private String textoEvento;
    private boolean visitada;
    private boolean requiereLuz;

    // Habitaciones vecinas:
    private Habitacion norte;
    private Habitacion sur;
    private Habitacion este;
    private Habitacion oeste;

    // Estado de cerraduras:
    private boolean norteCerrada;
    private boolean surCerrada;
    private boolean esteCerrada;
    private boolean oesteCerrada;

    // IDs de cada llave;
    private String idLlaveNorte;
    private String idLlaveSur;
    private String idLlaveEste;
    private String idLlaveOeste;

    private List<Objeto> objetos;
    private Enemigo enemigo;
    private TipoHabitacion tipo;

    public enum TipoHabitacion {
        NORMAL, OSCURA, GUARDIAN, TESORO, SALIDA
    }

    public enum Direccion {
        NORTE, SUR, ESTE, OESTE
    }

    private Direccion opuesta(Direccion direccion) {
        switch (direccion) {
            case NORTE:
                return Direccion.SUR;
            case SUR:
                return Direccion.NORTE;
            case ESTE:
                return Direccion.OESTE;
            case OESTE:
                return Direccion.ESTE;
            default:
                return Direccion.NORTE;
        }
    }

    public TipoHabitacion getTipoHabitacion(){
        return tipo;
    }

    public Habitacion(String id, String nombre, String descripcion, String descripcionCorta, TipoHabitacion tipo) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.descripcionCorta = descripcionCorta;
        this.tipo = tipo;
        this.norteCerrada = false;
        this.surCerrada = false;
        this.esteCerrada = false;
        this.oesteCerrada = false;
        this.visitada = false;
        this.objetos = new ArrayList<>(5);
    }

    // ########################
    // - NAVEGACION Y SALIDAS -
    // ########################

    public Habitacion getNorte() {
        return norte;
    }

    public Habitacion getSur() {
        return sur;
    }

    public Habitacion getEste() {
        return este;
    }

    public Habitacion getOeste() {
        return oeste;
    }

    public void setNorte(Habitacion norte) {
        this.norte = norte;
    }

    public void setSur(Habitacion sur) {
        this.sur = sur;
    }

    public void setEste(Habitacion este) {
        this.este = este;
    }

    public void setOeste(Habitacion oeste) {
        this.oeste = oeste;
    }

    public String getId() {
        return id;
    }

    public String getIdLlave(Direccion direccion) {
        switch (direccion) {
            case NORTE:
                return idLlaveNorte;
            case SUR:
                return idLlaveSur;
            case ESTE:
                return idLlaveEste;
            case OESTE:
                return idLlaveOeste;
            default:
                return "";
        }
    }

    public void setCerradura(Direccion direccion, Boolean cerrada) {
        switch (direccion) {
            case NORTE:
                this.norteCerrada = cerrada;
                break;
            case SUR:
                this.surCerrada = cerrada;
                break;
            case ESTE:
                this.esteCerrada = cerrada;
                break;
            case OESTE:
                this.oesteCerrada = cerrada;
                break;
            default:
                break;
        }
    }

    public void setIdLlave(Direccion direccion, String id){
        switch (direccion) {
            case NORTE:
                this.idLlaveNorte = id;
                break;
            case SUR:
                this.idLlaveSur = id;
                break;
            case ESTE:
                this.idLlaveEste = id;
                break;
            default:
                this.idLlaveOeste = id;
                break;
        }
    }

    public boolean puertaCerradaEnDireccion(Direccion direccion){
        switch (direccion) {
            case NORTE: return norteCerrada;
            case SUR: return surCerrada;
            case ESTE: return esteCerrada;
            case OESTE: return oesteCerrada;
            default: return true;
        }
    }

    public void marcarVisitada() {
        this.visitada = true;
    }

    public boolean isVisitada() {
        return visitada;
    }

    public Habitacion getSalida(Direccion direccion) {
        switch (direccion) {
            case NORTE:
                return norte;
            case SUR:
                return sur;
            case ESTE:
                return este;
            case OESTE:
                return oeste;
            default:
                return null;
        }
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    private void setSalida(Direccion direccion, Habitacion habitacion) {
        switch (direccion) {
            case NORTE:
                norte = habitacion;
                break;
            case SUR:
                sur = habitacion;
                break;
            case ESTE:
                este = habitacion;
                break;
            case OESTE:
                oeste = habitacion;
                break;
        }
    }

    public boolean haySalida(Direccion direccion) {
        switch (direccion) {
            case NORTE:
                return (getNorte() != null) ? true : false;
            case SUR:
                return (getSur() != null) ? true : false;
            case ESTE:
                return (getEste() != null) ? true : false;
            case OESTE:
                return (getOeste() != null) ? true : false;
            default:
                return false;
        }
    }

    public void conectar(Direccion direccion, Habitacion otra) {
        if (otra == null) {
            return;
        }

        setSalida(direccion, otra);
        otra.setSalida(opuesta(direccion), this);
    }

    public boolean puertaCerrada(Direccion direccion) {
        switch (direccion) {
            case NORTE:
                return norteCerrada;
            case SUR:
                return surCerrada;
            case ESTE:
                return esteCerrada;
            case OESTE:
                return oesteCerrada;
            default:
                return true;
        }
    }

    public boolean abrirPuerta(Direccion direccion, Objeto llave) {
        if (!puertaCerrada(direccion)) {
            return true;
        } else {
            if (llave != null && llave.getId().equals(getIdLlave(direccion))) {
                setCerradura(direccion, false);
                return true;
            } else {
                return false;
            }
        }
    }

    public void observar() {
        // getNombre() + ":\n" + getDescripcion()
        String linea = "+------------------------------------------------------------------+";
        String formato = "| %-65s|%n";
        System.out.println(linea);
        System.out.printf(formato, this.nombre);
        System.out.println(linea);
        System.out.println((visitada) ? this.descripcionCorta : descripcionCorta);
        System.out.println();
        if (objetos != null && objetos.size() > 0) {
            System.out.printf("La habitacion contiene: ");
            for (Objeto objeto : objetos) {
                if (objeto != null) {
                    System.out.printf("%s  ", objeto.getNombre());
                }
            }
            System.out.println();
        } else {
            System.out.println("La habitación parece estar vacía.");
        }
        if (this.enemigo != null) {
            System.out.println("\nEl Guardián te bloquea el paso. No podrás salir mientras siga en pie.");
        }
        System.out.println(linea);
        System.out.println();
    }

    // ########################
    // - Métodos de Objetos -
    // ########################

    public void anadirObjeto(Objeto objeto) {
        objetos.add(objeto);
    }

    public void quitarObjeto(Objeto objeto) {
        objetos.remove(objeto);
    }

    public Objeto buscarObjeto(String objeto) {
        objeto = objeto.trim().toLowerCase();
        for (Objeto obj : objetos) {
            if (obj.getNombre() != null && obj.getNombre().trim().toLowerCase().equals(objeto)) {
                return obj;
            }
        }
        return null;
    }

    // ########################
    // - Métodos de Enemigos -
    // ########################

    public boolean tieneEnemigoVivo() {
        if (this.enemigo != null && this.enemigo.getVida() > 0) {
            return true;
        } else {
            return false;
        }
    }

    public void setEnemigo(Enemigo enemigo) {
        this.enemigo = enemigo;
    }

    public Enemigo getEnemigo() {
        return enemigo;
    }

}
