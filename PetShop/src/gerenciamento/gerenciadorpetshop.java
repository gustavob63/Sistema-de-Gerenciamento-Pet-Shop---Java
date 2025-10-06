package gerenciamento;

import modelo.*;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class gerenciadorpetshop {
    private List<cliente> clientes;
    private List<pet> pets;
    private List<servico> servicoscontratados;

    public gerenciadorpetshop() {
        this.clientes = new ArrayList<>();
        this.pets = new ArrayList<>();
        this.servicoscontratados = new ArrayList<>();
    }

    public void adicionarcliente(cliente cliente) {
        this.clientes.add(cliente);
        System.out.println("Cliente " + cliente.getNome() + " cadastrado com sucesso!");
    }

    public List<cliente> listarclientes() {
        return clientes;
    }

    public cliente buscarcliente(String nome) {
        for (cliente c : clientes) {
            if (c.getNome().equalsIgnoreCase(nome)) {
                return c;
            }
        }
        return null;
    }
    
    public boolean excluircliente(cliente cliente) {
        for (servico s : servicoscontratados) {
            if (s.getClienteContratante().equals(cliente)) {
                System.out.println("ERRO: Não é possível excluir o cliente. Ele possui serviços contratados ativos.");
                return false;
            }
        }
        return clientes.remove(cliente);
    }

    public void adicionarpet(pet pet) {
        this.pets.add(pet);
        pet.getDono().adicionarPet(pet);
        System.out.println("Pet " + pet.getNome() + " de " + pet.getDono().getNome() + " cadastrado com sucesso!");
    }

    public pet buscarpet(String nomepet, cliente dono) {
        for (pet p : dono.getPets()) {
            if (p.getNome().equalsIgnoreCase(nomepet)) {
                return p;
            }
        }
        return null;
    }
    
    public boolean excluirpet(pet pet) {
        for (servico s : servicoscontratados) {
            if (s.getPetAtendido().equals(pet)) {
                System.out.println("ERRO: Não é possível excluir o pet. Ele possui serviços contratados ativos.");
                return false;
            }
        }
        pet.getDono().getPets().remove(pet);
        return pets.remove(pet);
    }

    public boolean contratarservico(servico servico) {
        if (!servico.getClienteContratante().getPets().contains(servico.getPetAtendido())) {
            System.out.println("ERRO: O cliente só pode contratar serviços para um pet que ele possui cadastrado.");
            return false;
        }

        if (servico.getDataRealizacao().isBefore(LocalDate.now())) {
            System.out.println("ERRO: A data de agendamento deve ser futura.");
            return false;
        }

        this.servicoscontratados.add(servico);
        System.out.println("Serviço/Pacote contratado com sucesso para " + servico.getDataRealizacao() + "!");
        return true;
    }

    public List<servico> listarServicosContratados() {
        return servicoscontratados;
    }

    public boolean cancelarServico(int indice) {
        if (indice >= 0 && indice < servicoscontratados.size()) {
            servicoscontratados.remove(indice);
            return true;
        }
        return false;
    }
}