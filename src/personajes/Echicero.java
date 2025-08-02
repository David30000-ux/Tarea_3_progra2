/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personajes;

/**
 *
 * @author CompuFire
 */
public class Echicero extends Personaje {

    public Echicero(String nombre) {
        super(nombre, 50, 45); 
    }

    // Cada clase tiene su propia versión de atacar (Polimorfismo)
    @Override
    public void atacar(Personaje enemigo) {
        System.out.println(nombre + " lanza echizo de veneno.");
        enemigo.recibirDanio(ataque);
    }
}
