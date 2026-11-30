class Espada {
    String nombre;
    int poder;

    void mejorar() {
        poder += 10;
    }
}

class Codigo {
    public static void main(String[] args) {
        Espada link = new Espada();
        link.nombre = "Espada Maestra";
        link.poder = 30;

        Espada zelda = new Espada();
        zelda.nombre = "Espada Real";
        zelda.poder = 20;

        link.mejorar();
        Espada inventario = link;
        inventario.nombre = "Espada Maestra Despierta";

        System.out.println(link.nombre + ": " + link.poder);
        System.out.println(zelda.nombre + ": " + zelda.poder);
    }
}