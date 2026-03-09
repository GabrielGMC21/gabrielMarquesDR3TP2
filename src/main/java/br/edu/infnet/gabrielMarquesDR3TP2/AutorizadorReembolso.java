package br.edu.infnet.gabrielMarquesDR3TP2;

public interface AutorizadorReembolso {
    boolean autorizar(Paciente paciente, double valor);
}
