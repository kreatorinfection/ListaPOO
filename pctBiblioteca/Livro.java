package pctBiblioteca;

public class Livro {
    private String titulo;
    private String autor;
    private int quantidade;

    public Livro() {
    }

    public Livro(String titulo, String autor, int quantidadeDisponivel) {
        this.titulo = titulo;
        this.autor = autor;
        this.quantidade = quantidadeDisponivel;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getQuantidadeDisponivel() {
        return quantidade;
    }

    public void setQuantidadeDisponivel(int quantidadeDisponivel) {
        this.quantidade = quantidadeDisponivel;
    }

    public void exibirInfo() {
        System.out.println("titulo: " + titulo);
        System.out.println("autor: " + autor);
        System.out.println("quantidade disponível: " + quantidade);
    }

    public void emprestar() {
        if (quantidade > 0) {
            quantidade--;
            System.out.println("livro emprestado com sucesso");
        } else {
            System.out.println("livro indisponivel");
        }
    }
}