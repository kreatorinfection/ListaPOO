package pctBiblioteca;

public class Main {
    public static void main(String[] args) {

        LivroFisico livroFisico = new LivroFisico("Avatar lenda de aang Livro 1: Água","Michael Dante DiMartino e Bryan Konietzko",3,"prateleira A3");

        LivroDigital livroDigital = new LivroDigital("Black Clover","Yūki Tabata",5,12.5);

        livroFisico.exibirInfo();
        livroFisico.emprestar();

        System.out.println();

        livroDigital.exibirInfo();
        livroDigital.emprestar();
    }
}