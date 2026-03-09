package br.edu.infnet.gabrielMarquesDR3TP2;

import java.util.ArrayList;
import java.util.List;

// Fake: Implementação simplificada de HistoricoConsultas para testes, permitindo testes sem necessidade de banco de dados.

public class HistoricoConsultasFake implements  HistoricoConsultas{
    List<Consulta> consultas = new ArrayList<>();
    // Integração com AuditoriaSpy para validar registros de auditoria
    AuditoriaSpy auditoria = new AuditoriaSpy();

    @Override
    public void registrarConsulta(Consulta consulta) {
        // Registra auditoria ao adicionar consulta
        auditoria.registrarAuditoria();
        consultas.add(consulta);
    }

    @Override
    public List<Consulta> listarConsultas() {
        return consultas;
    }
}
