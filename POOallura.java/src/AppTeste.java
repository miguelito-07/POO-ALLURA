public class AppTeste {
    public static void main(String[] args) {
        Transporte Carro = new Transporte();

        Carro.setId(1);
        Carro.setAno(2024);
        Carro.setModelo("Onix");
        Carro.setCargaMaxima(500);
        Carro.setPotencia(2.0);


        System.out.println("CONSUMO: " + Carro.calcularConsumo());

    }
}
