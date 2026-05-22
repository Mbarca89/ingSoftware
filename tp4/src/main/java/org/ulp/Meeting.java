/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.ulp;

import java.util.*;

enum TipoMeeting{
    Chill,
    Fun,
    Sensual,
    Romantic,
    Exciting
}

/**
 *
 * @author kamil
 */
public class Meeting {
    private Date fecha;
    private TipoMeeting tipo; // aca no entendi mildis
    private int pointEarned;
    private StoryMatch storyMatch;
    private List<Place> places;

    public Meeting(Date fecha, TipoMeeting tipo, int pointEarned, StoryMatch storyMatch, List<Place> places) {
        this.fecha = fecha;
        this.tipo = tipo;
        this.pointEarned = pointEarned;
        this.storyMatch = storyMatch;
        this.places = places;
    }
}
