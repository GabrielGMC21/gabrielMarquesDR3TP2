package br.edu.infnet.gabrielMarquesDR3TP2;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class CalculadoraReembolsoTest {
    CalculadoraReembolso calculadoraTest;
    Paciente pacienteDummy;
    AutorizadorReembolso autorizadorMock;
    Consulta consultaSerTestada;

    @BeforeEach
    public void setUp() {
        calculadoraTest = new CalculadoraReembolso();
        pacienteDummy = new Paciente();
        pacienteDummy.nome = "Paciente Teste";

        // Mock: substitui AutorizadorReembolso com comportamento controlado
        autorizadorMock = mock(AutorizadorReembolso.class);
        when(autorizadorMock.autorizar(any(), anyDouble())).thenReturn(true);
        calculadoraTest.setAutorizadorReembolso(autorizadorMock);
    }

    public Consulta gerarConsulta(double valorGasto, double percentualCobertura) {
        return new Consulta(valorGasto, percentualCobertura, pacienteDummy);
    }

    public void comparaValoresDecimais(double valorEsperado, double valorCalculado) {
        assertEquals(valorEsperado, valorCalculado, 0.001, "O valor calculado deve ser igual ao valor esperado com uma margem de erro de 0.001.");
    }

    @Test
    public void deveRetornarValorReembolsoCorreto() {
        // Testa o cálculo correto do reembolso: 200 * (70/100) = 140
        consultaSerTestada = gerarConsulta(200, 70);
        double valorEsperado = 140;

        double valorCalculado = calculadoraTest.calcularReembolso(consultaSerTestada);

        assertEquals(valorEsperado, valorCalculado, 0.001, "O valor de reembolso calculado deve ser igual ao valor esperado.");
    }

    @Test
    public void deveRetornarZeroQuandoPercentualCoberturaForZero() {
        // Testa comportamento quando o percentual de cobertura é zero
        consultaSerTestada = gerarConsulta(200, 0);
        double valorEsperado = 0;

        double valorCalculado = calculadoraTest.calcularReembolso(consultaSerTestada);

        assertEquals(valorEsperado, valorCalculado, 0.001, "O valor de reembolso calculado deve ser zero quando o porcentual de cobertura for zero.");
    }

    @Test
    public void deveRetornarValorGastoQuandoPercentualCoberturaForCem() {
        // Testa comportamento quando o percentual de cobertura é 100%
        consultaSerTestada = gerarConsulta(100, 100);
        double valorEsperado = 100;

        double valorCalculado = calculadoraTest.calcularReembolso(consultaSerTestada);

        assertEquals(valorEsperado, valorCalculado, 0.001, "O valor de reembolso calculado deve ser igual ao valor gasto quando o porcentual de cobertura for cem.");
    }

    @Test
    public void deveRetornarHistoricoDeConsultas(){
            // Fake: implementação simplificada de HistoricoConsultas para teste
            // Substitui a implementação real com uma versão de teste controlada
            HistoricoConsultasFake historicoFake = new HistoricoConsultasFake();

            Consulta consulta1 = new Consulta(100, 70, pacienteDummy);
            Consulta consulta2 = new Consulta(200, 100, pacienteDummy);

            historicoFake.registrarConsulta(consulta1);
            historicoFake.registrarConsulta(consulta2);

            assertEquals(2, historicoFake.listarConsultas().size(), "O histórico de consultas deve conter as consultas adicionadas.");

    }

    @Test
    public void deveRetornarValorReembolsoCorretoComPlanoSaudeStub70() {
        // Stub: substitui PlanoSaude com implementação que retorna sempre 70%
        // Permite testar com porcentual de reembolso trazido do stub, garantindo previsibilidade
        PlanoSaudeStub70 planoSaudeStub = new PlanoSaudeStub70();
        double porcentualReembolso = planoSaudeStub.getPorcentualReembolso();

        consultaSerTestada = gerarConsulta(134, porcentualReembolso);
        double valorEsperado = 93.8;

        comparaValoresDecimais(valorEsperado, calculadoraTest.calcularReembolso(consultaSerTestada));
    }

    @Test
    public void deveRetornarValorReembolsoCorretoComPlanoSaudeStub90() {
        // Stub: substitui PlanoSaude com implementação que retorna sempre 90%
        // Permite testar com porcentual de reembolso trazido do stub, garantindo previsibilidade
        PlanoSaudeStub90 planoSaudeStub = new PlanoSaudeStub90();
        double porcentualReembolso = planoSaudeStub.getPorcentualReembolso();

        consultaSerTestada = gerarConsulta(143, porcentualReembolso);
        double valorEsperado = 128.7;

        comparaValoresDecimais(valorEsperado, calculadoraTest.calcularReembolso(consultaSerTestada));
    }



    @Test
    public void deveLancarExcecaoQuandoConsultaNaoAutorizada() {
        // Mock: altera comportamento para simular consulta não autorizada
        // Verifica se a exceção é lançada corretamente no cenário de negação
        when(autorizadorMock.autorizar(any(), anyDouble())).thenReturn(false);
        consultaSerTestada = gerarConsulta(200, 70);

        assertThrows(RuntimeException.class, () -> {
            calculadoraTest.calcularReembolso(consultaSerTestada);
        }, "Deve lançar uma exceção quando a consulta não for autorizada para reembolso.");
    }

    @Test
    public void deveLancarExcecaoQuandoValorReembolsoExcedeLimite() {
        // Testa condição de limite: valor calculado (300 * 0.70 = 210) excede 150
        // Valida que o sistema rejeita reembolsos acima do limite permitido
        consultaSerTestada = gerarConsulta(300, 70);

        assertThrows(RuntimeException.class, () -> {
            calculadoraTest.calcularReembolso(consultaSerTestada);
        }, "Deve lançar uma exceção quando o valor de reembolso exceder o limite permitido.");
    }

    @Test
    public void deveRetornarValorReembolsoCorretoComVariosDubles(){
        // Integra múltiplos dubles: Mock (autorizador) + Stub (plano de saúde) + helper (método de geração de consulta)
        // Valida que a calculadora funciona corretamente com múltiplas dependências
        PlanoSaudeStub90 planoSaudeStub = new PlanoSaudeStub90();
        double porcentualReembolso = planoSaudeStub.getPorcentualReembolso();

        consultaSerTestada = gerarConsulta(150,porcentualReembolso);
        double valorEsperado = 135;
        double valorCalculado = calculadoraTest.calcularReembolso(consultaSerTestada);

        assertEquals(valorEsperado, valorCalculado, 0.001, "O valor de reembolso calculado deve ser igual ao valor esperado com uma margem de erro de 0.001.");
    }

    @AfterEach
    public void tearDown() {
        calculadoraTest = null;
        pacienteDummy = null;
        autorizadorMock = null;
        consultaSerTestada = null;
    }

}
