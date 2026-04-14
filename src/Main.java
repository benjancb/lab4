public class Main {
    public static void main(String[] args) {

        Perro perro = new Perro("Firulais", 5, "Labrador");
        Gato gato = new Gato("Michi", 3, true);

        perro.mostrarInfo();
        perro.hacerSonido();

        System.out.println();

        gato.mostrarInfo();
        gato.hacerSonido();
    }
}