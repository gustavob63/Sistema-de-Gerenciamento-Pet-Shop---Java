package modelo;

public class pet {
    private String nome;
    private String especie;
    private String raca;
    private int idade;
    private double peso;
    private cliente dono;

    public pet(String nome, String especie, String raca, int idade, double peso, cliente dono) {
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.idade = idade;
        this.peso = peso;
        this.dono = dono;
    }

    public String getNome() {
        return nome;
    }


    public cliente getDono() {
        return dono;
    }
    
    @Override
    public String toString() {
        return "Pet [Nome: " + nome + ", Espécie: " + especie + ", Raça: " + raca + ", Dono: " + dono.getNome() + "]";
    }
}