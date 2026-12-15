package com.vestevez.criptadeleco;

public class Objeto {

    public enum TipoObjeto {
        LLAVE, ARMA, CONSUMIBLE, LUZ, TESORO, ARMADURA
    }

    private String id;
    private String comando; //Implementar para búsqueda.
    private String nombre;
    private String descripcion;
    private TipoObjeto tipo;
    private int valor;
    private boolean cogible;
    private int usos;
    private boolean encendido;

    public Objeto(String id, String nombre, String descripcion, TipoObjeto tipo, int valor, boolean cogible, int usos) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.valor = valor;
        this.cogible = cogible;
        this.usos = usos;
    }

    // ########################
    // - Getters -
    // ########################

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public TipoObjeto getTipo() {
        return tipo;
    }

    public int getValor() {
        return valor;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getUsos() {
        return usos;
    }

    public boolean getCogible(){
        return cogible;
    }

    public void setUsos(int usos) {
        if (this.usos + usos < 0){
            this.usos = 0;
        }else{
            this.usos = usos;
        }
    }

    // ########################
    // - Lógica y estado -
    // ########################

    public void setEncendido(boolean encendido) {
        this.encendido = encendido;
    }

    public boolean isEncendido() {
        return encendido;
    }

    // TODO
    public String usar(Jugador jugador) {
        switch (tipo) {
            case CONSUMIBLE:
                jugador.curar(valor);
                consumirUso();
                return "Usas " + nombre + " y recuperas " + valor + " de energía.";
            case LUZ:
                encendido = !encendido;
                return encendido
                        ? "Enciendes " + nombre + "."
                        : "Apagas " + nombre + ".";
            case ARMA:
                jugador.equiparArma(this);
                return "Equipas " + nombre + ".";
            case ARMADURA:
                jugador.equiparArmadura(this);
                return "Te pones " + nombre + ".";
            case LLAVE:
                return "La llave no se usa así: prueba con «abrir norte».";
            case TESORO:
                return nombre + " no se usa directamente; llévalo contigo.";
            default:
                return "No puedes usar eso.";
        }
    }

    private void consumirUso() {
        if (usos > 0) {
            usos--;
        }
    }

    public boolean agotado() {
        if (this.usos == 0) {
            return true;
        } else {
            return false;
        }
    }

}
