public class Moto extends Veiculo {
    private int numeroCilindradas;

    public Moto(String placa, String marca, int numeroCilindradas) {
        super(placa, marca);
        this.numeroCilindradas = numeroCilindradas;
    }

    @Override
    public String toString() {
        return super.toString() + "\nNúmero de cilindradas: " + numeroCilindradas;
    }

    public int getNumeroCilindradas() {
        return numeroCilindradas;
    }

    public void setNumeroCilindradas(int numeroCilindradas) {
        this.numeroCilindradas = numeroCilindradas;
    }
}
