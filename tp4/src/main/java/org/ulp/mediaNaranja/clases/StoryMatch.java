/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.ulp.mediaNaranja.clases;

import org.ulp.mediaNaranja.enums.EstadoMatch;

import java.time.LocalDate;
import java.util.List;

/**
 * @author kamil
 */

public class StoryMatch {
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private int totalPoints;
    private boolean matchExitoso;
    private EstadoMatch estado; // será un boolean y no entendi?
    private Single Soltero1;
    private Single Soltero2;
    private List<Meeting> meetings;

    public StoryMatch() {
    }

    public StoryMatch(LocalDate fechaInicio, LocalDate fechaFin, int totalPoints, boolean matchExitoso, EstadoMatch estado, Single Soltero1, Single Soltero2, List<Meeting> meetings) {
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.totalPoints = totalPoints;
        this.matchExitoso = matchExitoso;
        this.estado = estado;
        this.Soltero1 = Soltero1;
        this.Soltero2 = Soltero2;
        this.meetings = meetings;
    }

    public void addMeeting(Meeting meeting) {
        meetings.add(meeting);
    }
    public int calcularTotalPoints(){
        int total = 0;
        for(Meeting meeting : meetings){
            totalPoints+=meeting.getPointEarned();
        }
        return total;
    }
    public void cerrarMatch(){
        this.totalPoints = calcularTotalPoints();
        this.matchExitoso = esMatch();
        this.fechaFin = LocalDate.now();
    }
    public boolean esMatch(){
        return calcularTotalPoints() >= 80;
    }
}
