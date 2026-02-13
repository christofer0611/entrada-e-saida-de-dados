import java.util.Scanner;

public class SaidadeDados {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Olá, seja bem-vindo.");

        System.out.println("Por favor digite seu nome completo:");

        String nome = scanner.nextLine();

        System.out.println("Digite seu CPF:");

        long CPF = scanner.nextLong(); // Usei o long pois as pessoas costumam apenas digitar os números todos juntos, mas sei qua há uma pequena chance de clocarem "." e/ou "-". O mais lógico seria usar String, mas por ser apenas uma atividade eu optei por usar 0 maximo de comandos diferentes!

        System.out.println("Digite sua idade:");

        int idade = scanner.nextInt();

        System.out.println("Digite seu peso:");

        double peso = scanner.nextDouble();

        System.out.println("Digite sua altura:");

        double altura = scanner.nextDouble();

        System.out.println();
        String e = scanner.nextLine();// Tive que adicionar esta linha por que sem ela o código simplesmente termina sem deixar que coloque o estado civil. Fça o teste e veja por si mesmo. Se foi algum erro meu por favor me informe qual foi, pois não encontrei!

        System.out.println("Digite seu estado civil:");

        String estado = scanner.nextLine();
        scanner.close();
        System.out.println("Obrigado pela atenção!");
    }
}
