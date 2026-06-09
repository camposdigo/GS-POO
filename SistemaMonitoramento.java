import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Classe principal com menu interativo e integracao dos sistemas exigidos no PDF.
public class SistemaMonitoramento {
    private static final String SISTEMA = "Mission Control AI - Modulo Java POO";
    private static final String NAVE = "Aquila-7";
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Sensor> sensores = new ArrayList<>();
    private static final List<SistemaPropulsao> propulsoes = new ArrayList<>();
    private static DadosMissao dadosMissao;

    public static void main(String[] args) {
        inicializarSistema();
        executarMenuPrincipal();
    }

    private static void inicializarSistema() {
        SensorTemperatura temperatura = new SensorTemperatura("THERMAL-01", "Temperatura avionica Aquila-7", 42.0);
        SensorPressao pressao = new SensorPressao("HULL-01", "Pressao do casco pressurizado", 220.0);
        SensorRadiacao radiacao = new SensorRadiacao("SAA-01", "Radiacao orbital / passagem SAA", 6.0);

        sensores.add(temperatura);
        sensores.add(pressao);
        sensores.add(radiacao);
        for (Sensor sensor : sensores) {
            if (sensor instanceof ComponenteEspacial) {
                ((ComponenteEspacial) sensor).ligar();
            }
        }

        propulsoes.add(new PropulsaoQuimica("P40", "Motor quimico principal Aquila-7", 980.0, "hidrogenio liquido", 0.92));
        propulsoes.add(new PropulsaoEletrica("ION-7", "Motor ionico auxiliar Aquila-7", 420.0, 180.0, 0.86));
        dadosMissao = new DadosMissao(NAVE, "Operacao nominal", "Orbita baixa / passagem de solo",
                "LEO 408 km | inclinacao 51.6 graus", "2026", 82.5, "Terra -> Lua -> Marte", 4);
    }

    private static void executarMenuPrincipal() {
        int opcao;
        do {
            System.out.println("\n=== " + SISTEMA + " ===");
            System.out.println("Nave: " + NAVE);
            System.out.println("1 - Verificar telemetria dos sensores");
            System.out.println("2 - Controlar propulsao");
            System.out.println("3 - Gerenciar dados da missao");
            System.out.println("4 - Simular incidente orbital");
            System.out.println("5 - Exibir briefing completo");
            System.out.println("0 - Sair");
            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    verificarSensores();
                    break;
                case 2:
                    controlarPropulsao();
                    break;
                case 3:
                    gerenciarDadosMissao();
                    break;
                case 4:
                    simularAlertas();
                    break;
                case 5:
                    exibirStatusCompleto();
                    break;
                case 0:
                    System.out.println("Mission Control encerrado. Aquila-7 permanece em telemetria nominal.");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }

    private static void verificarSensores() {
        System.out.println("\n--- Telemetria Aquila-7 ---");
        for (Sensor sensor : sensores) {
            double valor = sensor.lerValor();
            String nivel = classificarAlerta(valor, sensor.getLimiteAlerta());
            System.out.printf("%s: %.2f | Limite: %.2f | Funcionamento: %s%n",
                    sensor.retornarTipo(), valor, sensor.getLimiteAlerta(),
                    sensor.verificarFuncionamento() ? "OK" : "FALHA");
            emitirAlerta(sensor.retornarTipo(), valor, sensor.getLimiteAlerta(), nivel);
        }
    }

    private static void controlarPropulsao() {
        SistemaPropulsao propulsao = escolherPropulsao();
        if (propulsao == null) {
            return;
        }

        System.out.println("\n1 - Ligar motor");
        System.out.println("2 - Desligar motor");
        System.out.println("3 - Acelerar");
        int opcao = lerInteiro("Escolha: ");

        try {
            switch (opcao) {
                case 1:
                    propulsao.ligar();
                    break;
                case 2:
                    propulsao.desligar();
                    break;
                case 3:
                    double potencia = lerDouble("Potencia desejada (0-100): ");
                    propulsao.acelerar(potencia);
                    System.out.printf("Empuxo gerado: %.2f kN%n", propulsao.calcularEmpuxo());
                    System.out.println("Checklist AGC: queima registrada para analise de trajetoria.");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        } catch (IllegalArgumentException | IllegalStateException erro) {
            System.out.println("[ALERTA] " + erro.getMessage());
        }
    }

    private static SistemaPropulsao escolherPropulsao() {
        System.out.println("\n--- Propulsoes ---");
        for (int i = 0; i < propulsoes.size(); i++) {
            SistemaPropulsao propulsao = propulsoes.get(i);
            System.out.printf("%d - %s (%s)%n", i + 1, propulsao.getNome(), propulsao.getTipo());
        }
        int indice = lerInteiro("Escolha o sistema: ") - 1;
        if (indice < 0 || indice >= propulsoes.size()) {
            System.out.println("Sistema de propulsao invalido.");
            return null;
        }
        return propulsoes.get(indice);
    }

    private static void gerenciarDadosMissao() {
        System.out.println("\n--- Dados da Missao Aquila-7 ---");
        System.out.println("1 - Ver resumo publico");
        System.out.println("2 - Acessar coordenadas protegidas");
        System.out.println("3 - Alterar coordenadas");
        System.out.println("4 - Atualizar combustivel");
        System.out.println("5 - Atualizar trajetoria");
        System.out.println("6 - Atualizar tripulantes");
        System.out.println("7 - Atualizar fase operacional");
        System.out.println("8 - Atualizar segmento orbital");
        int opcao = lerInteiro("Escolha: ");

        try {
            switch (opcao) {
                case 1:
                    System.out.println(dadosMissao.resumoPublico());
                    break;
                case 2:
                    System.out.println("Coordenadas: " + dadosMissao.acessarCoordenadas(lerTexto("Codigo de acesso: ")));
                    break;
                case 3:
                    String codigo = lerTexto("Codigo de acesso: ");
                    String coordenadas = lerTexto("Novas coordenadas: ");
                    dadosMissao.alterarCoordenadas(coordenadas, codigo);
                    System.out.println("Coordenadas atualizadas.");
                    break;
                case 4:
                    dadosMissao.setNivelCombustivel(lerDouble("Novo nivel de combustivel (0-100): "));
                    break;
                case 5:
                    dadosMissao.setTrajetoria(lerTexto("Nova trajetoria: "));
                    break;
                case 6:
                    dadosMissao.setNumeroTripulantes(lerInteiro("Numero de tripulantes: "));
                    break;
                case 7:
                    dadosMissao.setFaseOperacional(lerTexto("Nova fase operacional: "));
                    break;
                case 8:
                    dadosMissao.setSegmentoOrbital(lerTexto("Novo segmento orbital: "));
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        } catch (IllegalArgumentException | SecurityException erro) {
            System.out.println("[CRITICO] " + erro.getMessage());
        }
    }

    private static void simularAlertas() {
        System.out.println("\n--- Simulacao de Incidente Orbital ---");
        dadosMissao.setFaseOperacional("Atencao");
        dadosMissao.setSegmentoOrbital("Transito SAA com ruido de comunicacao");
        verificarSensores();
        dadosMissao.setNivelCombustivel(15.0);
        System.out.println("[ALERTA] AGC 1202 simulado: sobrecarga executiva durante transito SAA.");
        System.out.println("[ATENCAO] Acao recomendada: reduzir carga computacional, monitorar radiacao e priorizar telemetria critica.");
    }

    private static void exibirStatusCompleto() {
        System.out.println("\n--- Briefing Completo Mission Control AI ---");
        System.out.println(dadosMissao.resumoPublico());

        System.out.println("\nComponentes de telemetria:");
        for (Sensor sensor : sensores) {
            if (sensor instanceof ComponenteEspacial) {
                ComponenteEspacial componente = (ComponenteEspacial) sensor;
                System.out.printf("%s | ID: %s | Status: %s | Diagnostico: %s%n",
                        componente.getNome(), componente.getId(), componente.getStatus(), componente.executarDiagnostico());
            }
        }

        System.out.println("\nPropulsao:");
        for (SistemaPropulsao propulsao : propulsoes) {
            System.out.printf("%s | Tipo: %s | Ligado: %s | Potencia: %.1f%% | Empuxo: %.2f kN%n",
                    propulsao.getNome(), propulsao.getTipo(), propulsao.isLigado() ? "sim" : "nao",
                    propulsao.getPotenciaAtual(), propulsao.calcularEmpuxo());
        }
        System.out.println("\nConclusao: sistema Java POO conectado ao mesmo universo operacional do Mission Control AI.");
    }

    private static String classificarAlerta(double valor, double limite) {
        if (valor >= limite * 1.5) {
            return "CRITICO";
        }
        if (valor >= limite * 1.2) {
            return "ALERTA";
        }
        if (valor > limite) {
            return "ATENCAO";
        }
        return "NORMAL";
    }

    private static void emitirAlerta(String tipoSensor, double valor, double limite, String nivel) {
        if (!"NORMAL".equals(nivel)) {
            System.out.printf("[%s] %s acima do limite: %.2f > %.2f%n", nivel, tipoSensor, valor, limite);
            System.out.println("Resposta operacional: registrar no log da missao e acionar checklist de contingencia.");
        }
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException erro) {
                System.out.println("Digite um numero inteiro valido.");
            }
        }
    }

    private static double lerDouble(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Double.parseDouble(scanner.nextLine().replace(",", "."));
            } catch (NumberFormatException erro) {
                System.out.println("Digite um numero valido.");
            }
        }
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }
}
