package pctCarros;

public class Main {
    public static void main(String[] args) {

        Carro carro = new Carro("toyota","corolla",2025,4
        );

        Moto moto = new Moto("honda","cb 500",2024,500
        );

        System.out.println("carro ");
        carro.exibirInfo();

        System.out.println();

        System.out.println(" moto ");
        moto.exibirInfo();
    }
}