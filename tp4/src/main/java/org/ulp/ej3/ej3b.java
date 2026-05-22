package org.ulp.ej3;

class Ubicacion {
    private int id;
    private String calle1;
    private String calle2;

    public Ubicacion(int id, String calle1, String calle2) {
        this.id = id;
        this.calle1 = calle1;
        this.calle2 = calle2;
    }
}

class Semaforo {
    private int numero;
    private String tipo;
    private String estado;
    private Ubicacion ubicacion;

    public Semaforo(int numero, String tipo, String estado, Ubicacion ubicacion) {
        this.numero = numero;
        this.tipo = tipo;
        this.estado = estado;
        this.ubicacion = ubicacion;
    }
}