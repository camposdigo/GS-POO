// Classe com encapsulamento: dados sensiveis ficam privados e passam por validacao.
public class DadosMissao {
    private String nomeMissao;
    private String faseOperacional;
    private String segmentoOrbital;
    private String coordenadas;
    private String codigoAcesso;
    private double nivelCombustivel;
    private String trajetoria;
    private int numeroTripulantes;

    public DadosMissao(String nomeMissao, String faseOperacional, String segmentoOrbital, String coordenadas,
            String codigoAcesso, double nivelCombustivel, String trajetoria, int numeroTripulantes) {
        setNomeMissao(nomeMissao);
        setFaseOperacional(faseOperacional);
        setSegmentoOrbital(segmentoOrbital);
        setCodigoAcesso(codigoAcesso);
        alterarCoordenadas(coordenadas, codigoAcesso);
        setNivelCombustivel(nivelCombustivel);
        setTrajetoria(trajetoria);
        setNumeroTripulantes(numeroTripulantes);
    }

    public String acessarCoordenadas(String codigoInformado) {
        validarCodigo(codigoInformado);
        return coordenadas;
    }

    public void alterarCoordenadas(String novasCoordenadas, String codigoInformado) {
        validarCodigo(codigoInformado);
        if (novasCoordenadas == null || novasCoordenadas.trim().isEmpty()) {
            throw new IllegalArgumentException("As coordenadas nao podem ser vazias.");
        }
        coordenadas = novasCoordenadas;
    }

    public void setCodigoAcesso(String novoCodigo) {
        if (novoCodigo == null || novoCodigo.length() < 4) {
            throw new IllegalArgumentException("O codigo de acesso deve ter pelo menos 4 caracteres.");
        }
        codigoAcesso = novoCodigo;
    }

    public String getNomeMissao() {
        return nomeMissao;
    }

    public void setNomeMissao(String nomeMissao) {
        if (nomeMissao == null || nomeMissao.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome da missao nao pode ser vazio.");
        }
        this.nomeMissao = nomeMissao;
    }

    public String getFaseOperacional() {
        return faseOperacional;
    }

    public void setFaseOperacional(String faseOperacional) {
        if (faseOperacional == null || faseOperacional.trim().isEmpty()) {
            throw new IllegalArgumentException("A fase operacional nao pode ser vazia.");
        }
        this.faseOperacional = faseOperacional;
    }

    public String getSegmentoOrbital() {
        return segmentoOrbital;
    }

    public void setSegmentoOrbital(String segmentoOrbital) {
        if (segmentoOrbital == null || segmentoOrbital.trim().isEmpty()) {
            throw new IllegalArgumentException("O segmento orbital nao pode ser vazio.");
        }
        this.segmentoOrbital = segmentoOrbital;
    }

    public double getNivelCombustivel() {
        return nivelCombustivel;
    }

    public void setNivelCombustivel(double nivelCombustivel) {
        if (nivelCombustivel < 0 || nivelCombustivel > 100) {
            throw new IllegalArgumentException("O nivel de combustivel deve estar entre 0 e 100%.");
        }
        this.nivelCombustivel = nivelCombustivel;
        if (nivelCombustivel < 20) {
            System.out.println("[ALERTA] Combustivel abaixo de 20%.");
        }
    }

    public String getTrajetoria() {
        return trajetoria;
    }

    public void setTrajetoria(String trajetoria) {
        if (trajetoria == null || trajetoria.trim().isEmpty()) {
            throw new IllegalArgumentException("A trajetoria nao pode ser vazia.");
        }
        this.trajetoria = trajetoria;
    }

    public int getNumeroTripulantes() {
        return numeroTripulantes;
    }

    public void setNumeroTripulantes(int numeroTripulantes) {
        if (numeroTripulantes < 0) {
            throw new IllegalArgumentException("O numero de tripulantes nao pode ser negativo.");
        }
        this.numeroTripulantes = numeroTripulantes;
    }

    public String resumoPublico() {
        return String.format("Missao: %s | Fase: %s | Segmento: %s%nCombustivel: %.1f%% | Trajetoria: %s | Tripulantes: %d",
                nomeMissao, faseOperacional, segmentoOrbital, nivelCombustivel, trajetoria, numeroTripulantes);
    }

    private void validarCodigo(String codigoInformado) {
        if (codigoAcesso == null) {
            return;
        }
        if (!codigoAcesso.equals(codigoInformado)) {
            throw new SecurityException("Codigo de acesso invalido.");
        }
    }
}
