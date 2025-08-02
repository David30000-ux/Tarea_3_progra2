/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personajes;

/**
 *
 * @author CompuFire
 */
public class Nomuerto extends Personaje {

    public Nomuerto(String nombre) {
        super(nombre, 65, 50);
    }

    // Cada clase tiene su propia versión de atacar (Polimorfismo)
    @Override
    public void atacar(Personaje enemigo) {
        System.out.println(nombre + " Lanza aliento Putrido.");
        enemigo.recibirDanio(ataque);
    }
}