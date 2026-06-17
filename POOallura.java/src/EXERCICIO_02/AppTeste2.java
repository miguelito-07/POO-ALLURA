package EXERCICIO_02;

import java.time.LocalDate;

public class AppTeste2 {
    public static void main(String[] args) {
        Produto bola = new Produto();

        bola.setId(1);
        bola.setNome("Nike");
        bola.setDescricao("Bola oficial Nike");
        bola.setValidade(LocalDate.of(2026, 6, 20));

        System.out.println("Dias restantes: " + bola.CalcularDiasRestantes());
    }
}
