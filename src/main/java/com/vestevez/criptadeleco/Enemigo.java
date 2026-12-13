package com.vestevez.criptadeleco;
import java.util.concurrent.ThreadLocalRandom;

public class Enemigo {
    private String nombre;
    private String descripcion;
    private int vida;
    private int vidaMaxima;
    private int danio;
    private boolean bloqueaSalida;
    private String debilidad;
    private Objeto botin;
    private boolean agresivo;

    public Enemigo(String nombre, String descripcion, int vida, int danio, boolean bloqueaSalida, boolean agresivo, String debilidad, Objeto botin){
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.vida = vida;
        this.vidaMaxima = vida;
        this.danio = danio;
        this.bloqueaSalida = bloqueaSalida;
        this.agresivo = ThreadLocalRandom.current().nextBoolean();
        this.debilidad = debilidad;
        this.botin = botin;
    }

    // ########################
    //      - Getters -
    // ########################

    public int getVida() {
        return vida;
    }

    public Objeto getBotin() {
        return botin;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public String getDebilidad() {
        return debilidad;
    }

    public boolean isAgresivo(){
        return agresivo;
    }

    // ########################
    //  - Combate y estado -
    // ########################

    public String recibirDanio(int cantidad, Objeto arma){
        if(arma != null && arma.getNombre().trim().toLowerCase().equals(this.debilidad)){
            cantidad = cantidad * 2;
        }
        if (vida - cantidad < 0){
            vida = 0;
        }else{
            vida -= cantidad;
        }
        return "El guardián ha recibido " + cantidad + " de daño.";
    }

    public String atacar(Jugador jugador){
        jugador.recibirDanio(danio);
        return "Recibes " + jugador.danioRecibido(danio) + " de daño.";
    }

    public boolean estaVivo(){
        if (vida <= 0){
            return false;
        }else{
            return true;
        }
    }
}
