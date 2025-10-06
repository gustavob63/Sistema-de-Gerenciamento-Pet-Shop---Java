package principal;

import gerenciamento.gerenciadorpetshop;
import modelo.*;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class petshopapp {
    private static gerenciadorpetshop gerenciador = new gerenciadorpetshop();
    private static Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        System.out.println("--- Sistema de Gerenciamento Pet Shop ---");

        int opcao = -1;
        while (opcao != 0) {
            exibirMenuPrincipal();
            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine();
                
                try {
                    switch (opcao) {
                        case 1: gerenciarClientes(); break;
                        case 2: gerenciarPets(); break;
                        case 3: gerenciarServicos(); break;
                        case 0: System.out.println("Encerrando o sistema..."); break;
                        default: System.out.println("Opção inválida. Tente novamente.");
                    }
                } catch (Exception e) {
                    System.out.println("Ocorreu um erro: " + e.getMessage());
                    scanner.nextLine();
                }
            } else {
                System.out.println("Entrada inválida. Digite um número.");
                scanner.nextLine();
                opcao = -1;
            }
        }
    }
    
    private static void exibirMenuPrincipal() {
        System.out.println("\n--- MENU PRINCIPAL ---");
        System.out.println("1. Gerenciar Clientes (Cadastro, Busca, Exclusão)");
        System.out.println("2. Gerenciar Pets (Cadastro, Vínculo, Busca, Exclusão)");
        System.out.println("3. Gerenciar Serviços e Pacotes (Contratação, Cancelamento)");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void gerenciarClientes() {
        System.out.println("\n--- GERENCIAR CLIENTES ---");
        System.out.println("1. Cadastrar Novo Cliente");
        System.out.println("2. Listar Todos os Clientes");
        System.out.println("3. Buscar/Excluir Cliente por Nome");
        System.out.print("Opção: ");
        int opcao = scanner.nextInt();
        scanner.nextLine();

        if (opcao == 1) {
            System.out.print("Nome: ");
            String nome = scanner.nextLine();
            if (nome.trim().isEmpty()) {
                System.out.println("Nome é obrigatório.");
                return;
            }
            System.out.print("Telefone: ");
            String telefone = scanner.nextLine();
            System.out.print("E-mail: ");
            String email = scanner.nextLine();
            
            cliente novo = new cliente(nome, telefone, email);
            gerenciador.adicionarcliente(novo);

        } else if (opcao == 2) {
            List<cliente> lista = gerenciador.listarclientes();
            if (lista.isEmpty()) {
                System.out.println("Nenhum cliente cadastrado.");
                return;
            }
            System.out.println("\n--- LISTA DE CLIENTES ---");
            for (int i = 0; i < lista.size(); i++) {
                System.out.println((i + 1) + ". " + lista.get(i));
            }
        } else if (opcao == 3) {
            System.out.print("Digite o nome do cliente para buscar: ");
            String nomeBusca = scanner.nextLine();
            cliente cliente = gerenciador.buscarcliente(nomeBusca);

            if (cliente != null) {
                System.out.println("\nCLIENTE ENCONTRADO:");
                System.out.println(cliente);
                
                System.out.print("Deseja EXCLUIR este cliente? (S/N): ");
                String decisao = scanner.nextLine();
                if (decisao.equalsIgnoreCase("S")) {
                    if (gerenciador.excluircliente(cliente)) {
                        System.out.println("Cliente excluído com sucesso.");
                    } else {
                    	
                    }
                }
            } else {
                System.out.println("Cliente não encontrado.");
            }
        }
    }

    private static void gerenciarPets() {
        System.out.println("\n--- GERENCIAR PETS ---");
        System.out.println("1. Cadastrar Novo Pet");
        System.out.println("2. Listar Todos os Pets");
        System.out.println("3. Buscar/Excluir Pet");
        System.out.print("Opção: ");
        int opcao = scanner.nextInt();
        scanner.nextLine();

        if (opcao == 1) {
            System.out.print("Nome do Dono (Cliente) do Pet: ");
            String nomeDono = scanner.nextLine();
            cliente dono = gerenciador.buscarcliente(nomeDono);

            if (dono == null) {
                System.out.println("Cliente não encontrado. Cadastre o cliente primeiro.");
                return;
            }

            System.out.print("Nome do Pet: ");
            String nomePet = scanner.nextLine();
            System.out.print("Espécie: ");
            String especie = scanner.nextLine();
            System.out.print("Raça: ");
            String raca = scanner.nextLine();
            
            System.out.print("Idade (anos): ");
            int idade = scanner.nextInt();
            System.out.print("Peso (kg): ");
            double peso = scanner.nextDouble();
            scanner.nextLine();

            pet novo = new pet(nomePet, especie, raca, idade, peso, dono);
            gerenciador.adicionarpet(novo);

        } else if (opcao == 2) {
            List<pet> lista = gerenciador.listarclientes().stream()
                .flatMap(c -> c.getPets().stream())
                .toList();
            
            if (lista.isEmpty()) {
                System.out.println("Nenhum pet cadastrado.");
                return;
            }
            
            System.out.println("\n--- LISTA DE PETS ---");
            for (pet p : lista) {
                System.out.println(p);
            }
        } else if (opcao == 3) {
             System.out.print("Nome do Dono (Cliente) do Pet: ");
             String nomeDono = scanner.nextLine();
             cliente dono = gerenciador.buscarcliente(nomeDono);

             if (dono == null) {
                 System.out.println("Cliente não encontrado.");
                 return;
             }
             
             System.out.print("Nome do Pet para buscar/excluir: ");
             String nomeBusca = scanner.nextLine();
             pet pet = gerenciador.buscarpet(nomeBusca, dono);
             
             if (pet != null) {
                 System.out.println("\nPET ENCONTRADO:");
                 System.out.println(pet);
                 
                 System.out.print("Deseja EXCLUIR este pet? (S/N): ");
                 String decisao = scanner.nextLine();
                 if (decisao.equalsIgnoreCase("S")) {
                     if (gerenciador.excluirpet(pet)) {
                         System.out.println("Pet excluído com sucesso.");
                     }
                 }
             } else {
                 System.out.println("Pet não encontrado para este cliente.");
             }
        }
    }
    
    private static void gerenciarServicos() {
        System.out.println("\n--- GERENCIAR SERVIÇOS ---");
        System.out.println("1. Contratar Serviço Avulso");
        System.out.println("2. Contratar Pacote de Serviços");
        System.out.println("3. Listar Serviços/Pacotes Contratados");
        System.out.println("4. Cancelar Serviço/Pacote");
        System.out.print("Opção: ");
        int opcao = scanner.nextInt();
        scanner.nextLine();

        if (opcao == 1 || opcao == 2) {
            System.out.print("Nome do Cliente Contratante: ");
            String nomeCliente = scanner.nextLine();
            cliente cliente = gerenciador.buscarcliente(nomeCliente);
            if (cliente == null) {
                System.out.println("Cliente não encontrado.");
                return;
            }

            System.out.print("Nome do Pet que receberá o serviço: ");
            String nomePet = scanner.nextLine();
            pet pet = gerenciador.buscarpet(nomePet, cliente);
            if (pet == null) {
                System.out.println("Pet não encontrado ou não pertence a este cliente.");
                return;
            }

            System.out.print("Data da realização (dd/MM/yyyy): ");
            String dataStr = scanner.nextLine();
            LocalDate dataRealizacao = LocalDate.parse(dataStr, DATE_FORMATTER);
            
            servico novoServico = null;
            
            if (opcao == 1) {
                System.out.print("Descrição do Serviço (Ex: Banho e Tosa, Consulta): ");
                String descricao = scanner.nextLine();
                System.out.print("Preço Base: R$");
                double preco = scanner.nextDouble();
                scanner.nextLine();

                novoServico = new servicoavulso(descricao, dataRealizacao, cliente, pet, preco);

            } else if (opcao == 2) {
                System.out.print("Descrição do Pacote (Ex: Mensal VIP): ");
                String descricao = scanner.nextLine();
                System.out.print("Percentual de Desconto (ex: 10): ");
                double desconto = scanner.nextDouble();
                scanner.nextLine();

                pacoteservicos pacote = new pacoteservicos(descricao, dataRealizacao, cliente, pet, desconto);
                
                pacote.adicionarServico(new servicoavulso("Banho e Tosa", dataRealizacao, cliente, pet, 60.0));
                pacote.adicionarServico(new servicoavulso("Hospedagem (1 dia)", dataRealizacao, cliente, pet, 80.0));

                novoServico = pacote;
            }

            if (novoServico != null) {
                gerenciador.contratarservico(novoServico);
            }
        
        } else if (opcao == 3) {
            List<servico> lista = gerenciador.listarServicosContratados();
            if (lista.isEmpty()) {
                System.out.println("Nenhum serviço ou pacote contratado.");
                return;
            }
            System.out.println("\n--- SERVIÇOS/PACOTES CONTRATADOS ---");
            for (int i = 0; i < lista.size(); i++) {
                System.out.println((i + 1) + ". " + lista.get(i));
            }

        } else if (opcao == 4) {
            List<servico> lista = gerenciador.listarServicosContratados();
             if (lista.isEmpty()) {
                 System.out.println("Nenhum serviço ou pacote contratado para cancelar.");
                 return;
             }
             System.out.println("\n--- CANCELAR SERVIÇO ---");
             for (int i = 0; i < lista.size(); i++) {
                 System.out.println((i + 1) + ". " + lista.get(i));
             }
             
             System.out.print("Digite o número do item para cancelar: ");
             int indice = scanner.nextInt();
             scanner.nextLine();
             
             if (gerenciador.cancelarServico(indice - 1)) {
                 System.out.println("Serviço/Pacote cancelado com sucesso.");
             } else {
                 System.out.println("Índice inválido.");
             }
        }
    }
}