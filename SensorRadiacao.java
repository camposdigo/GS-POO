import java.util.Random;

// Sensor concreto de radiacao orbital, incluindo contexto de passagem SAA.
public class SensorRadiacao extends ComponenteEspacial implements Sensor {
    private final Random random = new Random();
    private double limiteAlerta;
    private double ultimoValor;

    public SensorRadiacao(String id, String nome, double limiteAlerta) {
        super(id, nome, 24.0);
        setLimiteAlerta(limiteAlerta);
    }

    @Override
    public double lerValor() {
        ultimoValor = random.nextDouble() * 12.0;
        return ultimoValor;
    }

    @Override
    public boolean verificarFuncionamento() {
        return isLigado() && ultimoValor >= 0.0;
    }

    @Override
    public String retornarTipo() {
        return "Radiacao";
    }

    @Override
    public double getLimiteAlerta() {
        return limiteAlerta;
    }

    @Override
    public void setLimiteAlerta(double limiteAlerta) {
        if (limiteAlerta <= 0) {
            throw new IllegalArgumentException("O limite de radiacao deve ser positivo.");
        }
        this.limiteAlerta = limiteAlerta;
    }

    @Override
    public double getUltimoValor() {
        return ultimoValor;
    }

    @Override
    public String executarDiagnostico() {
        return verificarFuncionamento() ? "Sensor de radiacao operacional." : "Falha no sensor de radiacao.";
    }
}
