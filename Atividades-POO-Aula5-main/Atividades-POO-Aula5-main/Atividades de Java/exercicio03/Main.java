package exercicio03;

import java.util.ArrayList;

import java.util.Random;

public class Main {

    public static void main(String[] args) {
        ArrayList<String> nomes = new ArrayList<>();

        Random gerador = new Random();


        nomes.add("Alana");
        nomes.add("Kariane");
        nomes.add("Matheus");
        nomes.add("Pedro");
        nomes.add("Joana");

        int numero = gerador.nextInt(5);

        System.out.println("O nome aleatório é: " + nomes.get(numero));

    }
    
}
