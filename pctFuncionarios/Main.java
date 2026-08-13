package pctFuncionarios;

public class Main {
    public static void main(String[] args) {

        Gerente gerente = new Gerente("carlos",101,5000.00,1500.00);

        Vendedor vendedor = new Vendedor("ana",102,2500.00,800.00);

        gerente.exibirDados();
        System.out.println("salario final: R$ " + gerente.calcularSalario());

        System.out.println();

        vendedor.exibirDados();
        System.out.println("salario final: R$ " + vendedor.calcularSalario());
    }
}