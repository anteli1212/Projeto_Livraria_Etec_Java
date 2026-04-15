package projeto_livraria_etec_java;

public class Gerente extends Funcionario {
    
    public Gerente(String nome, double salario){
        super(nome, salario);
    }
    
    @Override
    void CalcularBonus(){
        System.out.println("Bonus: R$" + salario * 0.1);
    }
    
}
