public class Produto {

    private String nome;
    private double preco;
    private int estoque;
    private String categoria;


    public Produto(String nome, double preco, String categoria, int estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
        this.categoria = categoria;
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


    public int getEstoque() { return estoque; }

    public void setEstoque(int estoque) {}

    public String getCategoria(){
        return categoria;
    }

    public void setCategoria(String categoria){
        this.categoria = categoria;
    }


    public void exibirInfo() {
        System.out.println("===== PRODUTO =====");
        System.out.println("Produto: " + nome);
        System.out.println("Preco: R$ " + preco);
        System.out.println("Estoque: " + estoque);
        System.out.println("Categoria: " + categoria);

    }
}