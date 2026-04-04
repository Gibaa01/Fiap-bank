import java.util.Scanner; 

public class FiapBankAtm {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- cadastro e autenticacao ---

        // cadastro e nome
        System.out.println("Bem-vindo ao FIAP Bank!");
        System.out.print("Digite seu nome completo: ");

        String nomeCompleto = scanner.nextLine().trim();

        String primeiroNome = nomeCompleto.split(" ")[0];
        System.out.println("Olá, " + primeiroNome + "! Vamos cadastrar sua senha forte.");

        // senha forte
        String senhaCadastrada = "";
        boolean senhaValida = false;
       
        String regex = "^(?=.*[0-9])(?=.*[A-Z])(?=.*[!@#$%^&*()\\-+=?><]).{8,}$";

        while (!senhaValida) {
            System.out.println("\nA senha deve ter 8+ caracteres, 1 número, 1 maiúscula e 1 caractere especial.");
            System.out.print("Cadastre sua senha: ");
            senhaCadastrada = scanner.nextLine();

            if (senhaCadastrada.matches(regex)) {
                senhaValida = true;
                System.out.println("Senha cadastrada com sucesso!");
            } else {
                System.out.println("Senha fraca! Tente novamente seguindo os critérios.");
            }
        }

        // login
        int tentativas = 0;
        boolean autenticado = false;

        while (tentativas < 3 && !autenticado) {
            System.out.print("\nDigite sua senha para acessar o terminal: ");
            String senhaLogin = scanner.nextLine();

            if (senhaLogin.equals(senhaCadastrada)) {
                autenticado = true;
                System.out.println("Login realizado com sucesso!");
            } else {
                tentativas++;
                if (tentativas < 3) {
                    System.out.println("Senha incorreta! Tentativas restantes: " + (3 - tentativas));
                }
            }
        }

        // bloq dps de 3 erros 
        if (!autenticado) {
            System.out.println("ACESSO BLOQUEADO");
            scanner.close();
            return;
        }

        // menu e operacoes
        double saldo = 0.0;
        int opcao = 0;

        do {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("[1] Consultar Saldo");
            System.out.println("[2] Fazer Depósito");
            System.out.println("[3] Fazer Saque");
            System.out.println("[4] Sair");
            System.out.print("Escolha uma opção: ");

            // contra falha nma digitaccao 
            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
            } else {
                scanner.next(); //limpa opcao que nao esta no menu
                opcao = 0;
            }

            switch (opcao) {

                case 1:
                    //saldo com duas casas
                    System.out.printf("Seu saldo atual é: R$ %.2f\n", saldo);
                    break;

                case 2:
                    System.out.print("Valor do depósito: ");
                    if (scanner.hasNextDouble()) {
                        double valorDeposito = scanner.nextDouble();
                        // regras do deposito
                        if (valorDeposito > 0) {
                            saldo += valorDeposito;
                            System.out.println("Depósito realizado com sucesso!");
                        } else {
                            System.out.println("Erro: O valor do depósito deve ser positivo.");
                        }
                    } else {
                        System.out.println("Erro: Digite um valor numérico válido.");
                        scanner.next();
                    }
                    break;

                case 3:
                    System.out.print("Valor do saque: ");
                    if (scanner.hasNextDouble()) {
                        double valorSaque = scanner.nextDouble();
                        // regra de saque 
                        if (valorSaque > 0 && valorSaque <= saldo) {
                            saldo -= valorSaque;
                            System.out.println("Saque realizado com sucesso!");
                        } else {
                            System.out.println("Saque negado: Saldo insuficiente ou valor inválido.");
                        }
                    } else {
                        System.out.println("Erro: Digite um valor numérico válido.");
                        scanner.next();
                    }
                    break;

                case 4:
                    // termina o programa
                    System.out.println("O FIAP Bank agradece sua preferência!");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }

        } while (opcao != 4); // loop do menu 

        scanner.close();
    }
}