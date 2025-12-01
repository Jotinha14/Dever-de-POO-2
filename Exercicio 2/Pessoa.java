//Exercicio 2
import java.util.Scanner;
 
 public class Pessoa {
   private String nome;
    private int diaNascimento;
     private int mesNascimento;
      private int anoNascimento;
       private char sexo;
        private int idade;
        
        
       
      public Pessoa(){}
      
      public Pessoa(String nome, int dia, int mes, int ano, char sexo) {
        this.nome = nome;
         this.diaNascimento = dia;
          this.mesNascimento = mes;
           this.anoNascimento = ano;
            this.sexo = sexo;
    }  
    
    
       public String getNome() {
           return nome;
       }
   
         public void setNome(String nome) {
           this.nome = nome;
       }
   
       public int getDiaNascimento() {
           return diaNascimento;
       }
   
       public void setDiaNascimento(int diaNascimento) {
           this.diaNascimento = diaNascimento;
       }
   
       public int getMesNascimento() {
           return mesNascimento;
       }
   
       public void setMesNascimento(int mesNascimento) {
           this.mesNascimento = mesNascimento;
       }
   
       public int getAnoNascimento() {
           return anoNascimento;
       }
   
       public void setAnoNascimento(int anoNascimento) {
           this.anoNascimento = anoNascimento;
       }
   
       public char getSexo() {
           return sexo;
       }
   
       public void setSexo(char sexo) {
           this.sexo = sexo;
       }
   
       public int getIdade() {
           return idade;
       }
   
       public void calculaIdade(int diaAtual, int mesAtual, int anoAtual) {
           idade = anoAtual - anoNascimento;
           if (mesAtual < mesNascimento || 
               (mesAtual == mesNascimento && diaAtual < diaNascimento)) {
               idade--; 
           }
       }
   
       public void exibeDados() {
           System.out.println("\nDados da Pessoa:");
            System.out.println("Nome: " + nome);
             System.out.println("Idade: " + idade);
              System.out.println("Sexo: " + sexo);
       }

       public static void main(String[] args) {
           Scanner sc = new Scanner(System.in);
   
           System.out.println("Informe os dados da pessoa:");
            System.out.print("Nome: ");
             String nome = sc.nextLine();
              System.out.print("Dia nascimento: ");
           int dia = sc.nextInt();
             System.out.print("Mes nascimento: ");
           int mes = sc.nextInt();
             System.out.print("Ano nascimento: ");
           int ano = sc.nextInt();
             System.out.print("Sexo (F/M): ");
           char sexo = sc.next().charAt(0);
   
           Pessoa p = new Pessoa(nome, dia, mes, ano, sexo);
   
           System.out.println("\nInforme a data atual:");
             System.out.print("Dia: ");
           int diaAtual = sc.nextInt();
             System.out.print("Mes: ");
           int mesAtual = sc.nextInt();
             System.out.print("Ano: ");
           int anoAtual = sc.nextInt();
   
           p.calculaIdade(diaAtual, mesAtual, anoAtual);
           p.exibeDados();
   
           sc.close();
       }
   }