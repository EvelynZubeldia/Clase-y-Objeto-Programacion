class Kart {
    String piloto;
    int velocidad;

    void usarChampinon() {
        velocidad += 20;
    }
}

class Principal {
    public static void main(String[] args) {
        Kart kart1 = new Kart();
        kart1.piloto = "Yoshi";
        kart1.velocidad = 100;

        Kart kart2 = new Kart();
        kart2.piloto = "Toad";
        kart2.velocidad = 90;

        kart1.usarChampinon();
        Kart copia = kart1;
        copia.piloto = "Mario";

        System.out.println(kart1.piloto + ": " + kart1.velocidad + " km/h");
        System.out.println(kart2.piloto + ": " + kart2.velocidad + " km/h");
    }
}