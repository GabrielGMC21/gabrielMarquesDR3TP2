package br.edu.infnet.gabrielMarquesDR3TP2;

public class Consulta {
    private double valorGasto;
    private double percentualCobertura;
    private double valorReembolso;
    private Paciente paciente;

    public Consulta(double valorGasto, double percentualCobertura, Paciente paciente) {
        this.valorGasto = valorGasto;
        this.percentualCobertura = percentualCobertura;
        this.paciente = paciente;
    }

    public double getValorGasto() {
        return valorGasto;
    }

    public double getPercentualCobertura() {
        return percentualCobertura;
    }

    public double getValorReembolso() {
        return valorReembolso;
    }

    public void setValorReembolso(double valorReembolso) {
        this.valorReembolso = valorReembolso;
    }

    public Paciente getPaciente() {
        return paciente;
    }
}
