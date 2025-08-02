import java.util.Scanner;
import verificacao.Verificacao;


public class Main {
    public static void main(String[] args) {
        String regexPassword = "^(?=.*[A-Z])(?=.*[0-9]).+$";
        String regexLastName = "^(?=.*[0-9]).+$";
        String name = "";
        String lastName = "";
        String email = "";
        String password = "";


        Verificacao veriEmail = new Verificacao(name, lastName, email, password);

        Scanner input = new Scanner(System.in);

        while(true){
            System.out.println("Digite seu nome: ");
            name = input.nextLine();
            String resposta = veriEmail.verificacaoName(name);
            System.out.println(resposta);
            if (resposta.contains(name)){
                break;
            }
        }
        System.out.println(veriEmail.getName());

        while(true){
            System.out.println("Digite seu sobrenome: ");
            lastName = input.nextLine();
            String resposta = veriEmail.verificacaoLastName(lastName);
            System.out.println(resposta);
            if (resposta.contains(lastName)){
                break;
            }
        }
        System.out.println(veriEmail.getLastName());

        while(true){
            System.out.println("Digite sua senha: ");
            password = input.nextLine();
            String resposta = veriEmail.verificacaoPassword(password);
            System.out.println(resposta);
            if (resposta.contains(password)){
                break;
            }
        }
        System.out.println(veriEmail.getPassword());


        while (true){
            System.out.println("Digite seu email: ");
            email = input.nextLine();
            String resposta = veriEmail.verificacaoEmail(email);
            System.out.println(resposta);
            if (resposta.contains(email)){
                break;
            }
        };
        System.out.println(veriEmail.getEmail());

        System.out.println(veriEmail.getName() + veriEmail.getLastName()
        + veriEmail.getPassword() + veriEmail.getEmail());

    }
}