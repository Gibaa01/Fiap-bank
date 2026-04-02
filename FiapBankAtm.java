import java.util.Scanner; 

public class FiapBankAtm {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ---cadastro  ---

        // Cadastro de Nome
        System.out.println("Bem-vindo ao FIAP Bank!");
        System.out.print("Digite seu nome completo: ");

        String nomeCompleto = scanner.nextLine().trim();

        String primeiroNome = nomeCompleto.split(" ")[0];
        System.out.println("Olá, " + primeiroNome + "! Vamos cadastrar sua senha forte.");

        //  Cadastro de Senha Forte 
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
        }    }