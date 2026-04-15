package projeto_livraria_etec_java;

abstract class Funcionario implements Pagamento {
    String nome;
    double salario;
    
    public Funcionario(String nome, double salario){
        this.nome = nome;
        this.salario = salario;
    }
    
    public void MostrarDados(){
        System.out.println("Funcionario: " + nome);
        System.out.println("Salario: R$" + salario);
    }
    
    abstract void CalcularBonus();
    
}
