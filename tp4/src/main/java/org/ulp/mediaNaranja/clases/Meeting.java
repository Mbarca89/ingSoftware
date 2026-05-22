/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.ulp.mediaNaranja.clases;

import org.ulp.mediaNaranja.enums.TipoMeeting;
import org.ulp.mediaNaranja.enums.Valoracion;

import java.time.LocalDate;
import java.util.*;
/**
 *
 * @author kamil
 */
public class Meeting {
    private LocalDate fecha;
    private TipoMeeting tipo; // aca no entendi mildis
    private Valoracion valoracion;
    private int pointsEarned;
    private StoryMatch storyMatch;
    private List<Place> places;

    public Meeting(LocalDate fecha, TipoMeeting tipo, int pointEarned, StoryMatch storyMatch, List<Place> places) {
        this.fecha = fecha;
        this.tipo = tipo;
        this.pointsEarned = pointEarned;
        this.storyMatch = storyMatch;
        this.places = places;
    }

    public void addPlace(Place place) {
        places.add(place);
    }

    public int calcularPuntos() {
        int puntos = 0;

        if (valoracion == Valoracion.LIKE) {
            puntos += 20;
        } else if (valoracion == Valoracion.REGULAR) {
            puntos += 10;
        }

        puntos += places.size() * 5;

        this.pointsEarned = puntos;
        return puntos;
    }

    public int getPointEarned() {
        return pointsEarned;
    }
}
