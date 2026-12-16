package com.vestevez.criptadeleco;

public class Objeto {

    public enum TipoObjeto {
        MANUSCRITO, LLAVE, ARMA, CONSUMIBLE, LUZ, TESORO, ARMADURA
    }

    private String id;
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

    public boolean isEncendido() {
        return encendido;
    }

    // ########################
    // - Setters -
    // ########################

    public void setUsos(int usos) {
        if (this.usos + usos < 0){
            this.usos = 0;
        }else{
            this.usos = usos;
        }
    }

    public void setEncendido(boolean encendido) {
        this.encendido = encendido;
    }

    // ########################
    // - Lógica y estado -
    // ########################

    /**
     * Comprueba la cantidad de usos restantes del objeto.
     * 
     * @return (Si usos = 0 -> true)
     */
    public boolean agotado() {
        if (this.usos == 0) {
            return true;
        } else {
            return false;
        }
    }

}
