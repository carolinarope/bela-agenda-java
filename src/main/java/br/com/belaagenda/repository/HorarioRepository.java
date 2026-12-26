package br.com.belaagenda.repository;

import br.com.belaagenda.model.Estabelecimento;
import br.com.belaagenda.model.HorarioDisponivel;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/** Contrato de acesso às ofertas de horário de uma agenda. */
public interface HorarioRepository {
    /** Preserva a oferta original e devolve a instância registrada para a chave. */
    HorarioDisponivel registrarSeAusente(HorarioDisponivel oferta);

    Optional<HorarioDisponivel> buscar(Estabelecimento estabelecimento, LocalDateTime inicio);

    /** Ofertas na ordem de cadastro, sem permitir alterações na lista. */
    List<HorarioDisponivel> listar();
}
