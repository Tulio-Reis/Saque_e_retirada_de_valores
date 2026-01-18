import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double saldo = 0;
        String cliente = "Túlio Vasconcellos Soares Reis";
        String tipoDeConta = "Corrente";
        int escolha = 0;

        System.out.println("********************************");
        System.out.println(" ");
        System.out.println("Dados do cliente:");
        System.out.println(" ");
        System.out.println("Nome: " + cliente);
        System.out.println("Tipo da conta: " + tipoDeConta);
        System.out.println("Saldo da conta:" + saldo);
        System.out.println("********************************");
        System.out.println(" ");
        System.out.println(" ");
        System.out.println(" ");


        while (escolha != 4) {
            Scanner opcoes = new Scanner(System.in);
            Scanner valorDepositado = new Scanner(System.in);
            Scanner valorRetirado = new Scanner(System.in);
            System.out.println("Operações");
            System.out.println(" ");
            System.out.println("1- Consultar Saldo");
            System.out.println("2- Depositar Valor");
            System.out.println("3- Retirar Valor");
            System.out.println("4- Sair");
            System.out.println(" ");

            escolha = opcoes.nextInt();

            if (escolha == 4) {
                System.out.println("Banco Java agradece, tenha um bom dia");
                break;
            }
            if (escolha == 1)
                System.out.println("Seu saldo atual é: " + saldo);
            System.out.println(" ");

            if (escolha == 2) {
                System.out.println("Qual valor você gostaria de depositar?");
                double deposito = valorDepositado.nextInt();
                double saldoAtualizado = saldo + deposito;
                saldo += deposito;
                System.out.println("Seu novo saldo é de " + saldoAtualizado);
                System.out.println(" ");
            }

            if (escolha == 3 && saldo >= 0) {
                System.out.println("Qual valor você gostaria de retirar?");
                double retirada = valorRetirado.nextDouble();
                double saldoAtualizado = saldo - retirada;
                saldo -= retirada;
                if (saldo <= 0) {
                    System.out.println("Você não possui saldo o suficiente para realizar esta retirada.);
                }
                    if (saldo >= 0) {
                        System.out.println("Seu saldo atual é " + saldo);

                    }
                }
            }
        }
    }



