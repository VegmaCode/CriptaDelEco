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

    public String getDescripcion() {
        return descripcion;
    }

    public boolean getBloqueaSalida() {
        return bloqueaSalida;
    }

    // ########################
    //  - Combate y estado -
    // ########################

    /**
     * Recibe un valor, lo comprueba y modifica la vida del enemigo.
     * 
     * @param cantidad Cantidad de daño que recibe el enemigo.
     * @return Mensaje para el usuario con cantidad de daño recibido.
     */
    public String recibirDanio(int cantidad){
        if (vida - cantidad < 0){
            vida = 0;
        }else{
            vida -= cantidad;
        }
        return "El guardián ha recibido " + cantidad + " de daño.";
    }

    /**
     * Usa la función recibirDanio del objeto jugador que recibe y aplica el daño
     * del atributo danio.
     * 
     * @param jugador Objeto que va a recibir el daño
     * @return Mensaje para el usuario con cantidad de daño recibido.
     */
    public String atacar(Jugador jugador){
        jugador.recibirDanio(danio);
        return "Recibes " + jugador.danioRecibido(danio) + " de daño.";
    }

    /**
     * Comprueba el atributo "vida" y devuelve un boolean en función de
     * si es igual o menor a 0.
     * 
     * @return True si vida es mayor a 0
     */
    public boolean estaVivo(){
        return (vida <= 0) ? false : true;
    }
}
