package br.edu.infnet.gabrielMarquesDR3TP2;

//Stub: Implementação simplificada de PlanoSaude para testes. Retorna um valor fixo de 70%, garantindo previsibilidade nos testes de reembolso.

public class PlanoSaudeStub70 implements PlanoSaude {
    @Override
    public double getPorcentualReembolso() {
        return 70;
    }
}
