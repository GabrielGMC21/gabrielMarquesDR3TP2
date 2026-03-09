package br.edu.infnet.gabrielMarquesDR3TP2;

// Spy: Implementação de Auditoria que rastreia chamadas ao método registrarConsulta.

public class AuditoriaSpy implements Auditoria{
    public boolean consultaRegistrada = false;

    @Override
    public void registrarAuditoria(){
        consultaRegistrada = true;
    }
}
