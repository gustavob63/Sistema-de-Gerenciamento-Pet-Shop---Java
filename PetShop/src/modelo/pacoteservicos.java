package modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class pacoteservicos extends servico {
    private List<servicoavulso> servicosdopacote;
    private double percentualdesconto;

    public pacoteservicos(String descricao, LocalDate datarealizacao, cliente clientecontratante, pet petatendido, double percentualdesconto) {
    	
        super(descricao, datarealizacao, clientecontratante, petatendido);
        this.servicosdopacote = new ArrayList<>();
        this.percentualdesconto = percentualdesconto;
    }

    public void adicionarServico(servicoavulso servico) {
        this.servicosdopacote.add(servico);
    }

    @Override
    public double calcularPreco() {
        double precoTotal = 0;
        for (servicoavulso servico : servicosdopacote) {
            precoTotal += servico.calcularPreco();
        }
        return precoTotal * (1 - percentualdesconto / 100);
    }
    
    @Override
    public String toString() {
        return "Pacote [Descrição: " + descricao + ", Data: " + dataRealizacao + ", Pet: " + petAtendido.getNome() + ", Total de Serviços: " + servicosdopacote.size() + ", Preço c/ Desconto: R$" + String.format("%.2f", calcularPreco()) + "]";
    }
}