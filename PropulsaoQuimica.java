// Propulsao concreta com comportamento especifico para motor quimico.
public class PropulsaoQuimica extends SistemaPropulsao {
    private final String combustivel;
    private final double eficienciaCombustao;

    public PropulsaoQuimica(String id, String nome, double empuxoMaximo, String combustivel, double eficienciaCombustao) {
        super(id, nome, empuxoMaximo);
        if (eficienciaCombustao <= 0 || eficienciaCombustao > 1) {
            throw new IllegalArgumentException("Eficiencia de combustao deve estar entre 0 e 1.");
        }
        this.combustivel = combustivel;
        this.eficienciaCombustao = eficienciaCombustao;
    }

    @Override
    public void acelerar(double potencia) {
        super.acelerar(potencia);
        System.out.printf("Propulsao quimica usando %s em %.1f%% de potencia.%n", combustivel, getPotenciaAtual());
    }

    @Override
    public double calcularEmpuxo() {
        return getEmpuxoMaximo() * (getPotenciaAtual() / 100.0) * eficienciaCombustao;
    }

    @Override
    public String getTipo() {
        return "Quimica";
    }
}
