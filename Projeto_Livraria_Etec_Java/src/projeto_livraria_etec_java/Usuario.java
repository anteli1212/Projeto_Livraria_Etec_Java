package projeto_livraria_etec_java;

public class Usuario {
    String nome;
    int idade;
    
    public Usuario(String nome, int idade){
        this.nome = nome;
        this.idade = idade;
    }
    
    public void Apresentar(){
        System.out.println("Usuario '" + nome + "' tem " + idade + " anos!");
    }
}