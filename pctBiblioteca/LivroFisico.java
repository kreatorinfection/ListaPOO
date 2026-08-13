package pctBiblioteca;

public class LivroFisico extends Livro {
    private String localizacaoPrateleira;

    public LivroFisico(String titulo, String autor, int quantidadeDisponivel, String localizacaoPrateleira) {
        setTitulo(titulo);
        setAutor(autor);
        setQuantidadeDisponivel(quantidadeDisponivel);
        this.localizacaoPrateleira = localizacaoPrateleira;
    }

    public String getLocalizacaoPrateleira() {
        return localizacaoPrateleira;
    }

    public void setLocalizacaoPrateleira(String localizacaoPrateleira) {
        this.localizacaoPrateleira = localizacaoPrateleira;
    }

    public void exibirInfo() {
        System.out.println("titulo: " + getTitulo());
        System.out.println("autor: " + getAutor());
        System.out.println("quantidade disponível: " + getQuantidadeDisponivel());
        System.out.println("localização da prateleira: " + localizacaoPrateleira);
    }
}