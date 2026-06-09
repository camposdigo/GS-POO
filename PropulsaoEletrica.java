// Propulsao concreta com comportamento especifico para motor ionico/eletrico.
public class PropulsaoEletrica extends SistemaPropulsao {
    private final double consumoEnergiaKw;
    private final double fatorIonizacao;

    public PropulsaoEletrica(String id, String nome, double empuxoMaximo, double consumoEnergiaKw, double fatorIonizacao) {
        super(id, nome, empuxoMaximo);
        if (consumoEnergiaKw <= 0) {
            throw new IllegalArgumentException("Consumo de energia deve ser positivo.");
        }
        if (fatorIonizacao <= 0 || fatorIonizacao > 1) {
            throw new IllegalArgumentException("Fator de ionizacao deve estar entre 0 e 1.");
        }
        this.consumoEnergiaKw = consumoEnergiaKw;
        this.fatorIonizacao = fatorIonizacao;
    }

    @Override
    public void acelerar(double potencia) {
        super.acelerar(potencia);
        System.out.printf("Propulsao eletrica consumindo %.1f kW em %.1f%% de potencia.%n", consumoEnergiaKw, getPotenciaAtual());
    }

    @Override
    public double calcularEmpuxo() {
        return getEmpuxoMaximo() * Math.pow(getPotenciaAtual() / 100.0, 1.2) * fatorIonizacao;
    }

    @Override
    public String getTipo() {
        return "Eletrica";
    }
}
