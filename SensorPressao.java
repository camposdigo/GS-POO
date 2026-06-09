import java.util.Random;

// Sensor concreto de pressao usado na telemetria do casco.
public class SensorPressao extends ComponenteEspacial implements Sensor {
    private final Random random = new Random();
    private double limiteAlerta;
    private double ultimoValor;

    public SensorPressao(String id, String nome, double limiteAlerta) {
        super(id, nome, 20.0);
        setLimiteAlerta(limiteAlerta);
    }

    @Override
    public double lerValor() {
        ultimoValor = 50.0 + random.nextDouble() * 250.0;
        return ultimoValor;
    }

    @Override
    public boolean verificarFuncionamento() {
        return isLigado() && ultimoValor >= 0.0;
    }

    @Override
    public String retornarTipo() {
        return "Pressao";
    }

    @Override
    public double getLimiteAlerta() {
        return limiteAlerta;
    }

    @Override
    public void setLimiteAlerta(double limiteAlerta) {
        if (limiteAlerta <= 0) {
            throw new IllegalArgumentException("O limite de pressao deve ser positivo.");
        }
        this.limiteAlerta = limiteAlerta;
    }

    @Override
    public double getUltimoValor() {
        return ultimoValor;
    }

    @Override
    public String executarDiagnostico() {
        return verificarFuncionamento() ? "Sensor de pressao operacional." : "Falha no sensor de pressao.";
    }
}
