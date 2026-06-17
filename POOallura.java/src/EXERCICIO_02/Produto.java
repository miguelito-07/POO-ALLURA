package EXERCICIO_02;

import java.time.LocalDate;
import java.time.Period;

public class Produto {
    private Integer Id;
    private String nome;
    private String descricao;
    private LocalDate validade;

    public Produto() {

    }

    public Produto(Integer id, String nome, String descricao, LocalDate validade) {
        Id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.validade = validade;
    }

    public Integer getId() {
        return Id;
    }

    public void setId(Integer id) {
        Id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getValidade() {
        return validade;
    }

    public void setValidade(LocalDate validade) {
        this.validade = validade;
    }

    public Integer CalcularDiasRestantes() {
        LocalDate dataAtual = LocalDate.now();

        Period periodo = Period.between(dataAtual, validade);

        return periodo.getDays();

    }

}
