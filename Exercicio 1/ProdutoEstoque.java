 // Exercicio 1 
  import java.util.Scanner;
      
         public class ProdutoEstoque {
           private String nome;
            private double preco;
             private int quantidade;
      
          public ProdutoEstoque(String nome, double preco, int quantidade) {
              this.nome = nome;
               this.preco = preco;
                this.quantidade = quantidade;
          }
      
          public String getNome() {
              return nome;
          }
      
          public void setNome(String nome) {
              this.nome = nome;
          }
      
          public double getPreco() {
              return preco;
          }
      
          public void setPreco(double preco) {
              this.preco = preco;
          }
      
          public int getQuantidade() {
              return quantidade;
          }
      
          public void setQuantidade(int quantidade) {
              this.quantidade = quantidade;
          }
      
          public double valorTotalEstoque() {
              return preco * quantidade;
          }
      
          public void adicionarProduto(int quantidade) {
              this.quantidade += quantidade;
          }
      
          public void removerProduto(int quantidade) {
              this.quantidade -= quantidade;
          }
      
          public String toString() {
              return nome + " - " 
                     + quantidade + " unidades, "
                     + "Preço: R$ " + preco
                     + ", Valor total em estoque: R$ " + valorTotalEstoque();
          }
      
          public static void main(String[] args) {
              Scanner sc = new Scanner(System.in);
      
              System.out.println("Informe os dados do produto:");
               System.out.print("Produto: ");
                String nome = sc.nextLine();
      
              System.out.print("Quantidade Estoque: ");
               int quantidade = sc.nextInt();
      
              System.out.print("Preço: ");
               double preco = sc.nextDouble();
      
              ProdutoEstoque produto = new ProdutoEstoque(nome, preco, quantidade);
      
              System.out.println("\nDados do produto:");
               System.out.println(produto);
      
              System.out.print("\nDigite a quantidade para adicionar: ");
               int entrada = sc.nextInt();
                produto.adicionarProduto(entrada);
                 System.out.println("Dados atualizados: " + produto);
      
              System.out.print("\nDigite a quantidade para remover: ");
               int saida = sc.nextInt();
                produto.removerProduto(saida);
                 System.out.println("Dados atualizados: " + produto);
      
              sc.close();
          }
      }
       