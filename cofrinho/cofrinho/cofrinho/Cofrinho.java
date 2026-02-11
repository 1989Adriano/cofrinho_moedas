package cofrinho;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Cofrinho {
    
    // Cria uma lista vazia chamada Moeda = que recebe o nome = listaMoedas = que armazena os dados.
    private ArrayList<Moeda> listaMoedas = new ArrayList<>();    
    private Scanner teclado = new Scanner(System.in);
    
    // <---- MENU ---->
    // Menu Principal que inicia o Sistema.
    public void iniciarMenu() {
        int opcao = 0;                      
        
        // Inicia o Looping While do Menu caso o usuário não consiga digitar corretamente 
        while (opcao != 5) {                    
            System.out.println("\n------== Menu Cofrinho ==------");
            System.out.println("1 - Adicionar Moeda");
            System.out.println("2 - Listar Moedas");
            System.out.println("3 - Calcular Total em Reais");
            System.out.println("4 - Remover Moeda");
            System.out.println("5 - Sair");
            System.out.println("0 - Resetar Cofrinho");
            System.out.print("Escolha uma opção:\n>>>> ");   

            // Validação caso não for um número, ele vai dar erro e avisar o usuário.
            try {
                opcao = teclado.nextInt();                        
            } catch (InputMismatchException e) {
                System.out.println("Opção inválido. Tente novamente.");       
                teclado.next();
                continue;
            }     

            // Recebe a opção do usuário e encaminha para suas respectivos métodos.
            switch (opcao) {
                case 0:
                    resetarCofrinho();
                    break;
                case 1:
                    adicionar();
                    break;
                case 2:
                    listagemMoedas();
                    break;
                case 3:
                    double total = totalConvertido();
                    System.out.println("\n$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$" );
                    System.out.printf("Total no cofrinho em Reais: R$%.2f", total);
                    System.out.println("\n$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$");
                    break;
                case 4:
                    remover();                  
                    break;                       
                case 5:
                    System.out.println("\nFinalizando o programa!!");
                    teclado.close(); // Fecha o scanner ao sair
                    return;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
                    break;
            }
        }
    }

    // Método para resetar o cofrinho. Caso precise pegar todas as Moedas    
    public void resetarCofrinho() {
        System.out.print("\nVocê realmente deseja esvaziar cofrinho?(s/n)\n>>>> ");
        String confirmacao = teclado.next();
        
        if (confirmacao.equalsIgnoreCase("s")) { 
            listaMoedas.clear();
            System.out.println("\nO cofrinho foi completamente esvaziado!");
        } else {
            System.out.println("\nOperação cancelada. O cofrinho permanece intacto.");
        }
    }

    // <---- METODO ADICIONA A MOEDA NA LISTA---->
    public void adicionarMoeda(Moeda moeda) {
        listaMoedas.add(moeda);        
    }

    // <--- Menu adicionar --->
    // Menu onde o Usuário escolhe: qtd de moedas, e o valor  que quer converter para real.
    public void adicionar() {        
        double valorMoeda = 0.0;
        int qtdMoedas = 0;      

        System.out.println("\n-----== Menu adicionar Moeda ==-----");
        
        // Loop para garantir entrada de valor válida
        while (true) {
            // metodo = pega o valor como string, aceitando tanto '.' quanto ',' e ai transforma em valor(double)
            System.out.print("Digite o valor da Moeda/Nota (Ex: 0,25 ou 20,00):\n>>>> ");             
            try {                         
                String inputValor = teclado.next();
                String valorFormatado = inputValor.replace(",", ".");
                valorMoeda = Double.parseDouble(valorFormatado);
                if (valorMoeda <= 0) {
                    System.out.println("A quantidade deve ser maior que zero.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Digite o valor corretamente.\n");       
            }
        }
        
        while (true) {
            System.out.print("Digite a quantidade de Moedas/Notas com mesmo valor:\n>>>> ");
            try {            
                qtdMoedas = teclado.nextInt();
                if (qtdMoedas <= 0) {
                    System.out.println("A quantidade deve ser maior que zero.");                    
                } else {
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Quantidade inválida. Tente novamente.\n");
                teclado.next();              
            }
        }
        // Caso tudo ocorra bem ele envia os valores para o medoto tipoMoeda para escolher a conversão que sera feita.
        tipoMoeda(valorMoeda, qtdMoedas);
    } 
    
    public void tipoMoeda(double valorMoeda, int qtdMoedas ){
    int opcaoMoeda = 0; // Declare a variável localmente como int

        // Loop para que o usuário possa escolher o tipo da Moeda ou voltar ao menu
        while (true){
            System.out.println("\n-----== Tipo de Moeda Depositada ==-----");
            System.out.println("1 - Real");
            System.out.println("2 - Dólar");
            System.out.println("3 - Euro");
            System.out.println("4 - Voltar");
            System.out.print("Escolha a moeda:\n>>>> ");            
            
            try {                
                opcaoMoeda = teclado.nextInt();
                // chama os métodos
                if (opcaoMoeda >= 1 && opcaoMoeda <= 3) {
                    // Loop for corrigido: use 'int i = 0'
                    for (int i = 0; i < qtdMoedas; i++) {                       
                        switch (opcaoMoeda) {
                            case 1:
                                adicionarMoeda(new Real(valorMoeda));
                                break;
                            case 2:
                                adicionarMoeda(new Dolar(valorMoeda));
                                break;
                            case 3:
                                adicionarMoeda(new Euro(valorMoeda));
                                break;
                        }
                    }
                    System.out.printf("\nTotal de %d moedas/notas adicionadas ao cofrinho.\n", qtdMoedas);
                    
                    // Pergunta ao usuário se ele quer depositar mais moedas
                    System.out.print("\nDeseja depositar mais moedas? (s/n)\n>>>> ");
                    String continuar = teclado.next();
                    if (continuar.equalsIgnoreCase("n")) {
                        return; // Retorna para o menu principal
                    } else {
                        adicionar(); // Chama o método novamente para novo depósito
                        return;
                    }
                } else if (opcaoMoeda == 4) {
                    System.out.println("Voltando ao Menu Principal.");
                    return;
                } else {
                    System.out.println("Tipo de moeda inválido. Tente novamente.");
                }
            } catch (InputMismatchException e) {
                    System.out.println("Entrada inválida. Tente novamente.");
                    teclado.next();
            }
        }
    }

    // <---- REMOVER ---->
    public void remover() {
        if (listaMoedas.isEmpty()) {
            System.out.println("O cofrinho está vazio. Não há moedas para remover.");
            return;
        }

        int opcaoRemover;

        // Looping para garantir que o usuário escolha uma opção válida.
        while (true) {
            System.out.println("\n-----== Menu Remover Moeda ==-----");
            System.out.println("Moedas no cofrinho:");

            // Exibe a lista de moedas com um número na frente, fazendo a função de um ID.
            for (int i = 0; i < listaMoedas.size(); i++) {
                System.out.print((i + 1) + " - ");
                listaMoedas.get(i).info();
            }

            System.out.println("0 - Voltar ao Menu Principal");
            System.out.print("Escolha a moeda para remover (pelo número):\n>>>> ");

            try {                
                opcaoRemover = teclado.nextInt();

                if (opcaoRemover == 0) {
                    System.out.println("Voltando ao Menu Principal.");
                    return;
                } else if (opcaoRemover > 0 && opcaoRemover <= listaMoedas.size()) {
                    listaMoedas.remove(opcaoRemover - 1);
                    System.out.println("Moeda removida com sucesso!");
                    return;
                } else {
                    System.out.println("Opção inválida. Digite um número da lista.");
                }
            }
            catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Digite apenas números inteiros.");                
                teclado.next();
            }
        }
    }    

    // <---- LISTAGEM ---->
    // Verifica se a lista Moeda == moedas(que recebeu o valor moedas está vazio)
    public void listagemMoedas() {
        if (listaMoedas.isEmpty()) {
            System.out.println("O cofrinho está vazio.");
            return;
        }
        // Pega os dados listaMoedas, cria uma nova variavel moeda e print os valores para cada valor recebido.
        // aqui não aparece os indices, pois como é somente para ver a Moeda que esta listado dentro do cofre.
        System.out.println("\n-----== Moedas no cofrinho ==-----");
        for (Moeda moeda : listaMoedas) {
            moeda.info();
        }
    }

    // <---- TOTAL CONVERSÃO ---->
    // Soma todos os valores recebidos e convertidos na lista Moeda listaMoedas.
    public double totalConvertido() {
        double total = 0;

        for (Moeda moeda : listaMoedas) {
            total += moeda.converter();
        }
        return total;
    }
}
