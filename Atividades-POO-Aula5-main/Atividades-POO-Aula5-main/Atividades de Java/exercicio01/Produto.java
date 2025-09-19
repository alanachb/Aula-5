package exercicio01;

public class Produto {
    private String nome;
    private double preco;

    public Produto(){};

    public Produto(String nome, double preco){
        this.nome = nome;
        this.preco = preco;

        if(this.preco < 0){
            this.preco = 0.0;
            System.out.println("Preço inválido!");
        }
    };
}
