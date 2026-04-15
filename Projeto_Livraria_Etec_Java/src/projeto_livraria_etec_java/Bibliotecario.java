package projeto_livraria_etec_java;

public class Bibliotecario extends Funcionario {
    public Bibliotecario(String nome, double salario){
        super(nome, salario);
    }
    
    @Override
    void CalcularBonus(){
        System.out.println("Bonus: R$" + salario * 0.05);
    }
    
}
