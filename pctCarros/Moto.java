package pctCarros;

public class Moto extends Veiculos {
    private int cilindradas;

    public Moto(String marca, String modelo, int ano, int cilindradas) {
        setMarca(marca);
        setModelo(modelo);
        setAno(ano);
        this.cilindradas = cilindradas;
    }

    public int getCilindradas() {
        return cilindradas;
    }

    public void setCilindradas(int cilindradas) {
        this.cilindradas = cilindradas;
    }

    public void exibirInfo() {
        System.out.println("marca: " + getMarca());
        System.out.println("modelo: " + getModelo());
        System.out.println("ano: " + getAno());
        System.out.println("cilindradas: " + cilindradas + " cc");
    }
}