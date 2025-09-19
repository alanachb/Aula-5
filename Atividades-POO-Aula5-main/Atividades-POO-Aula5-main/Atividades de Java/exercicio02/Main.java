package exercicio02;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner Pessoa = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = Pessoa.nextLine();

        System.out.print("Digite sua idade: ");
        int idade = Pessoa.nextInt();
        Pessoa.nextLine();

        System.out.println("Seu nome é: " + nome + " sua idade é: " + idade);

        
    }
    
}
