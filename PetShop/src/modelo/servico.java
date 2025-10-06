package modelo;

import java.time.LocalDate;

public abstract class servico {
    protected String descricao;
    protected LocalDate dataRealizacao;
    protected cliente clienteContratante;
    protected pet petAtendido;

    public servico(String descricao, LocalDate dataRealizacao, cliente clienteContratante, pet petAtendido) {
        this.descricao = descricao;
        this.dataRealizacao = dataRealizacao;
        this.clienteContratante = clienteContratante;
        this.petAtendido = petAtendido;
    }

    public abstract double calcularPreco();

    public String getDescricao() {
        return descricao;
    }

    public LocalDate getDataRealizacao() {
        return dataRealizacao;
    }

    public cliente getClienteContratante() {
        return clienteContratante;
    }

    public pet getPetAtendido() {
        return petAtendido;
    }
}