package com.sena;

import java.util.ArrayList;

public class App {
    public static void main(String[] args) {

    // 1) creamos objetos (INSTANCIAS)

    Aprendiz aprendiz1 = new Aprendiz("777947869", "Oscar Gallego", "OsGal@gmail.com", 25);
    Aprendiz aprendiz2 = new Aprendiz("909644321", "María Torres", "MarTrr@gmail.com", 22);
    Aprendiz aprendiz3 = new Aprendiz("173789193", "Max Verstapen", "MaxVS@gmail.com", 28);

    // 2) guardamos los objetos en una lista

    ArrayList<Aprendiz> ficha = new ArrayList<>();
    ficha.add(aprendiz1);
    ficha.add(aprendiz2);
    ficha.add(aprendiz3);


    for (Aprendiz aprendiz : ficha) {
        aprendiz.mostrarInfo();
        System.out.println("----------------");
    }

    aprendiz1.setCorreo("OsGal@outlook.com");

    System.out.println("Información actualizada:");
    aprendiz1.mostrarInfo();

}
}
