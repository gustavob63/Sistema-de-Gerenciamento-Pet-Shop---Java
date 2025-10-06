package modelo;

import java.time.LocalDate;

public class servicoavulso extends servico {
    private double precoBase;

    public servicoavulso(String descricao, LocalDate dataRealizacao, cliente clienteContratante, pet petAtendido, double precoBase) {
        super(descricao, dataRealizacao, clienteContratante, petAtendido);
        this.precoBase = precoBase;
    }

    @Override
    public double calcularPreco() {
        return precoBase;
    }

    @Override
    public String toString() {
        return "Serviço Avulso [Descrição: " + descricao + ", Data: " + dataRealizacao + ", Pet: " + petAtendido.getNome() + ", Preço: R$" + calcularPreco() + "]";
    }
}
