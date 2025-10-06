package modelo;

import java.util.ArrayList;
import java.util.List;

public class cliente {
    private String nome;
    private String telefone;
    private String email;
    private List<pet> pets;

    public cliente(String nome, String telefone, String email) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.pets = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<pet> getPets() {
        return pets;
    }

    public void adicionarPet(pet pet) {
        this.pets.add(pet);
    }

    @Override
    public String toString() {
        return "Cliente [Nome: " + nome + ", Tel: " + telefone + ", Email: " + email + ", Pets Cadastrados: " + pets.size() + "]";
    }
}