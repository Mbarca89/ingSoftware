package org.ulp.ej3;


import java.util.List;

class Partido {
    private int cod;
    private String fecha;
    private String resultado;
    private List<Jugador> jugadores;

    public Partido(int cod, String fecha, String resultado, List<Jugador> jugadores) {
        this.cod = cod;
        this.fecha = fecha;
        this.resultado = resultado;
        this.jugadores = jugadores;
    }

    public void addJugador(Jugador jugador){
        jugadores.add(jugador);
        jugador.addPartido(this);
    }

    public List<Jugador> getJugadores() {
        return jugadores;
    }
}
class Jugador {
    private String nombre;
    private List<Partido> partidos;

    public Jugador(String nombre, List<Partido> partidos) {
        this.nombre = nombre;
        this.partidos = partidos;
    }

    public void addPartido(Partido partido) {
        partidos.add(partido);
    }
}
