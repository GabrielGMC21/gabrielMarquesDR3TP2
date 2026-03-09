package br.edu.infnet.gabrielMarquesDR3TP2;

public class CalculadoraReembolso {
    private AutorizadorReembolso autorizadorReembolso;

    public void setAutorizadorReembolso(AutorizadorReembolso autorizadorReembolso) {
        this.autorizadorReembolso = autorizadorReembolso;
    }

    public double calcularReembolso(Consulta consulta) {
        if(!autorizadorReembolso.autorizar(consulta.getPaciente(), consulta.getValorGasto())) {
            throw new RuntimeException("Consulta não autorizada para reembolso");
        }

        double reembolso = consulta.getValorGasto() * (consulta.getPercentualCobertura() / 100);

        if (reembolso > 150) {
            throw new RuntimeException("Valor de reembolso excede o limite permitido");
        }
        return reembolso;
    }
}
