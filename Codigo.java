class Kart {
    String piloto;
    int velocidad;

    void usarChampinon() {
        velocidad += 20;
    }
}

class Codigo {
    public static void main(String[] args) {
        Kart k1 = new Kart();
        k1.piloto = "Yoshi";
        k1.velocidad = 100;

        Kart k2 = new Kart();
        k2.piloto = "Toad";
        k2.velocidad = 90;

        k1.usarChampinon();
        Kart copia = k1;
        copia.piloto = "Mario";

        System.out.println(k1.piloto + ": " + k1.velocidad + " km/h");
        System.out.println(k2.piloto + ": " + k2.velocidad + " km/h");
    }
}