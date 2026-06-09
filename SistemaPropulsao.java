// Classe abstrata para compartilhar regras comuns entre sistemas de propulsao.
public abstract class SistemaPropulsao {
    private final String id;
    private final String nome;
    private boolean ligado;
    private double potenciaAtual;
    private final double empuxoMaximo;

    public SistemaPropulsao(String id, String nome, double empuxoMaximo) {
        if (empuxoMaximo <= 0) {
            throw new IllegalArgumentException("Empuxo maximo deve ser positivo.");
        }
        this.id = id;
        this.nome = nome;
        this.empuxoMaximo = empuxoMaximo;
        this.ligado = false;
        this.potenciaAtual = 0.0;
    }

    public void ligar() {
        ligado = true;
        System.out.println(nome + " ligado.");
    }

    public void desligar() {
        ligado = false;
        potenciaAtual = 0.0;
        System.out.println(nome + " desligado.");
    }

    public void acelerar(double potencia) {
        if (!ligado) {
            throw new IllegalStateException("Ligue o sistema de propulsao antes de acelerar.");
        }
        if (potencia < 0 || potencia > 100) {
            throw new IllegalArgumentException("A potencia deve estar entre 0 e 100%.");
        }
        potenciaAtual = potencia;
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public boolean isLigado() {
        return ligado;
    }

    public double getPotenciaAtual() {
        return potenciaAtual;
    }

    public double getEmpuxoMaximo() {
        return empuxoMaximo;
    }

    public abstract double calcularEmpuxo();

    public abstract String getTipo();
}
