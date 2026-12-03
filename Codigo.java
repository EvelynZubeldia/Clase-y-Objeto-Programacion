//Definimos la clase (el molde o plantilla)
class Kart {
    //Declaramos los atributos
    String piloto;
    int velocidad;

    //Declaramos el método, que va a actuar solo sobre el objeto que lo llama
    void usarChampinon() {
        velocidad += 20; //suma 20 a la velocidad del kart 
    }
}

//Clase principal donde se ejecuta el programa
class Principal {
    public static void main(String[] args) {

        //Creamos el primer objeto 
        Kart kart1 = new Kart();
        kart1.piloto = "Yoshi"; //usamos el operador punto para entrar en kart1 y darle valores a sus atributos
        kart1.velocidad = 100;

        //Creamos in segundo objeto totalmente independiente de kart1
        Kart kart2 = new Kart();
        kart2.piloto = "Toad";
        kart2.velocidad = 90;

        //Llamamos al método sin static solo sobre kart1
        //su velocidad sube de 100 a 120 
        kart1.usarChampinon();
        Kart copia = kart1; //no hay 'new' así que 'copia' apunta al misma objeto que 'kart1'
        copia.piloto = "Mario"; //al modificar 'copia' tambien se modifica 'kart1' porque apuntan al mismo kart

        //Mostramos los resultados
        System.out.println(kart1.piloto + ": " + kart1.velocidad + " km/h");    // Mario: 120 km/h
        System.out.println(kart2.piloto + ": " + kart2.velocidad + " km/h");    // Toad: 90 km/h
    }
}





