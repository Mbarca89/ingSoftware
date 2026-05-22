/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.ulp;

import java.util.Date; // o es mejor import java.sql.Date???
import java.util.List;
/**
 *
 * @author kamil
 */

enum EstadoMatch{
    Pendiente,
    EnProceso,
    Matched,
    UnMatched,
    Finalizado
}


public class StoryMatch {
    private Date fechaInicio;
    private Date fechaFin;
    private int totalPoints;
    private boolean matchExitoso;
        private EstadoMatch estado; // será un boolean y no entendi?
        private Single Soltero1;
        private Single Soltero2;
        private List<Meeting> meetings;
        
    public StoryMatch(){}

    public StoryMatch(Date fechaInicio, Date fechaFin, int totalPoints, boolean matchExitoso, EstadoMatch estado, Single Soltero1, Single Soltero2, List<Meeting> meetings) {
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.totalPoints = totalPoints;
            this.matchExitoso = matchExitoso;
        this.estado = estado;
        this.Soltero1 = Soltero1;
        this.Soltero2 = Soltero2;
        this.meetings = meetings;
    }
}
