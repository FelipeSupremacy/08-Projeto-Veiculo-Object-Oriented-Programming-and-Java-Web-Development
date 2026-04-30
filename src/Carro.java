public class Carro extends Veiculo {
    private int numeroPortas;

    public Carro(String placa, String marca, int numeroPortas) {
        super(placa, marca);
        this.numeroPortas = numeroPortas;
    }

    @Override
    public String toString() {
        return super.toString() + "\nNúmero de Portas: " + numeroPortas;
    }

    public int getNumeroPortas() {
        return numeroPortas;
    }
}
