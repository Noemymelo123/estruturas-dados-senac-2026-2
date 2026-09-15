import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        System.out.print("Informe a capacidade do estacionamento: ");
        int capacidade = ler.nextInt();

        Estacionamento estacionamento = new Estacionamento((capacidade));

        int opcao;

        do {
            System.out.println("== MENU ==");

            System.out.println("1 - Estacionar carro");
            System.out.println("2 - Retirar último carro");
            System.out.println("3 - Exibir carros");
            System.out.println("4 - Ver vagas disponíveis");
            System.out.println("0 - Encerrar");
            System.out.println("Escolha uma opção: ");

            opcao = ler.nextInt();
            ler.nextLine();
            switch (opcao) {

                case 1:
                    System.out.print("Digite a placa: ");
                    String placa = ler.nextLine();
                    estacionamento.estacionar(placa);
                    break;

                case 2:
                    estacionamento.sair();
                    break;

                case 3:
                    estacionamento.exibir();
                    break;

                case 4:
                    estacionamento.vagasDisponiveis();
                    break;

                case 0:
                    System.out.println("Sistema Encerrado.");
                    break;

                default:
                    System.out.println("Opção invalida");
            }

        } while (opcao != 0);
        ler.close();

    }
}
