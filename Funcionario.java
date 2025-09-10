package entities;

public class Funcionario {
   public String nome;
   public double salarioBruto;
   public double imposto;

   public double salarioLiquido(){
       return this.salarioBruto - this.imposto;
   }

   public double aumentarSalario(double porcentagem){
       return salarioBruto += salarioBruto * porcentagem / 100.0;
   }

   public String toString(){
       return nome + ", $ " + String.format("%.2f", salarioLiquido());
   }
}
