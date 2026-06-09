// Classe abstrata usada como base para componentes monitorados da Aquila-7.
public abstract class ComponenteEspacial {
    private final String id;
    private String nome;
    private boolean ligado;
    private double temperatura;

    public ComponenteEspacial(String id, String nome, double temperatura) {
        this.id = id;
        this.nome = nome;
        setTemperatura(temperatura);
        this.ligado = false;
    }

    public void ligar() {
        ligado = true;
        System.out.println(nome + " ligado.");
    }

    public void desligar() {
        ligado = false;
        System.out.println(nome + " desligado.");
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do componente nao pode ser vazio.");
        }
        this.nome = nome;
    }

    public boolean isLigado() {
        return ligado;
    }

    public String getStatus() {
        return ligado ? "LIGADO" : "DESLIGADO";
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        if (temperatura < -273.15) {
            throw new IllegalArgumentException("Temperatura abaixo do zero absoluto.");
        }
        this.temperatura = temperatura;
    }

    public abstract String executarDiagnostico();
}
