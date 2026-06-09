import java.util.Random;

// Sensor concreto que implementa a interface Sensor e herda de ComponenteEspacial.
public class SensorTemperatura extends ComponenteEspacial implements Sensor {
    private final Random random = new Random();
    private double limiteAlerta;
    private double ultimoValor;

    public SensorTemperatura(String id, String nome, double limiteAlerta) {
        super(id, nome, 22.0);
        setLimiteAlerta(limiteAlerta);
    }

    @Override
    public double lerValor() {
        ultimoValor = -20.0 + random.nextDouble() * 120.0;
        setTemperatura(ultimoValor);
        return ultimoValor;
    }

    @Override
    public boolean verificarFuncionamento() {
        return isLigado() && getTemperatura() < 120.0;
    }

    @Override
    public String retornarTipo() {
        return "Temperatura";
    }

    @Override
    public double getLimiteAlerta() {
        return limiteAlerta;
    }

    @Override
    public void setLimiteAlerta(double limiteAlerta) {
        if (limiteAlerta <= 0) {
            throw new IllegalArgumentException("O limite de temperatura deve ser positivo.");
        }
        this.limiteAlerta = limiteAlerta;
    }

    @Override
    public double getUltimoValor() {
        return ultimoValor;
    }

    @Override
    public String executarDiagnostico() {
        return verificarFuncionamento() ? "Sensor de temperatura operacional." : "Falha no sensor de temperatura.";
    }
}
