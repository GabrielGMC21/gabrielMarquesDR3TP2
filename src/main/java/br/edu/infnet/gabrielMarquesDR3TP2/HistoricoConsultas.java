package br.edu.infnet.gabrielMarquesDR3TP2;

import java.util.List;

public interface HistoricoConsultas {
    void registrarConsulta(Consulta consulta);
    List<Consulta> listarConsultas();
}
