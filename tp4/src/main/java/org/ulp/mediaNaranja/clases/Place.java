/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.ulp.mediaNaranja.clases;

import java.util.List;

/**
 *
 * @author kamil
 */
public class Place {
    private String nombre;
    private String tipo;
    private int pointsLugar;
    private List<Meeting> meetings;

    public Place() {}

    public Place(String nombre, String tipo, int pointsLugar, List<Meeting> meetings) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.pointsLugar = pointsLugar;
        this.meetings = meetings;
    }

    public int obtenerPuntaje() {
        return pointsLugar;
    }
}
