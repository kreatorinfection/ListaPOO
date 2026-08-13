package pctBiblioteca;

public class LivroDigital extends Livro {
    private double tamanhoArquivoMB;

    public LivroDigital(String titulo, String autor, int quantidadeDisponivel, double tamanhoArquivoMB) {
        setTitulo(titulo);
        setAutor(autor);
        setQuantidadeDisponivel(quantidadeDisponivel);
        this.tamanhoArquivoMB = tamanhoArquivoMB;
    }

    public double getTamanhoArquivoMB() {
        return tamanhoArquivoMB;
    }

    public void setTamanhoArquivoMB(double tamanhoArquivoMB) {
        this.tamanhoArquivoMB = tamanhoArquivoMB;
    }

    public void exibirInfo() {
        System.out.println("titulo: " + getTitulo());
        System.out.println("autor: " + getAutor());
        System.out.println("quantidade disponível: " + getQuantidadeDisponivel());
        System.out.println("tamanho do arquivo: " + tamanhoArquivoMB + " MB");
    }
}