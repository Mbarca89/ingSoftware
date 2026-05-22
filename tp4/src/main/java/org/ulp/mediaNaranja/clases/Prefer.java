/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.ulp.mediaNaranja.clases;

import org.ulp.mediaNaranja.enums.ECivil;
import org.ulp.mediaNaranja.enums.Level;

/**
 * @author kamil
 */
public class Prefer {
    private ECivil estadoCivilDeseado;
    private int edadMin;
    private int edadMax;
    private boolean aceptaHijos;
    private String sexoPreferido;
    private double alturaMin;
    private double alturaMax;
    private Level nivelCulturaMin;
    private Level cariniosoDeseado;
    private Level companerismoDeseado;
    private Level alegreDeseado;
    private String aficiones;
    private Single single;

    public Prefer() {
    }

    public Prefer(ECivil estadoCivilDeseado, int edadMin, int edadMax, boolean aceptaHijos, String sexoPreferido, double alturaMin, double alturaMax, Level nivelCulturaMin, Level cariniosoDeseado, Level companerismoDeseado, Level alegreDeseado, String aficiones) {
        this.estadoCivilDeseado = estadoCivilDeseado;
        this.edadMin = edadMin;
        this.edadMax = edadMax;
        this.aceptaHijos = aceptaHijos;
        this.sexoPreferido = sexoPreferido;
        this.alturaMin = alturaMin;
        this.alturaMax = alturaMax;
        this.nivelCulturaMin = nivelCulturaMin;
        this.cariniosoDeseado = cariniosoDeseado;
        this.companerismoDeseado = companerismoDeseado;
        this.alegreDeseado = alegreDeseado;
        this.aficiones = aficiones;
    }

    public void calcularCompatibilidad() {}

    public void modificarPreferencias() {}
}
