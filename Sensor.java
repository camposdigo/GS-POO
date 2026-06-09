// Interface que padroniza a leitura e verificacao dos sensores da missao.
public interface Sensor {
    double lerValor();

    boolean verificarFuncionamento();

    String retornarTipo();

    double getLimiteAlerta();

    void setLimiteAlerta(double limiteAlerta);

    double getUltimoValor();
}
