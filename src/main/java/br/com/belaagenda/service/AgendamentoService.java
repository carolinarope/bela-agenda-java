package br.com.belaagenda.service;

import br.com.belaagenda.model.Agendamento;
import br.com.belaagenda.model.Cliente;
import br.com.belaagenda.model.HorarioDisponivel;
import br.com.belaagenda.model.Servico;
import br.com.belaagenda.model.StatusAgendamento;
import br.com.belaagenda.model.Estabelecimento;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.ArrayList;
import java.util.List;

/**
 * Coordena o cadastro de ofertas de horário, a disponibilidade
 * e as solicitações de agendamento mantidas em memória.
 */
public class AgendamentoService {

    private record ChaveHorario(
            Estabelecimento estabelecimento,
            LocalDateTime inicio
    ) {
    }
    private final Map<ChaveHorario, HorarioDisponivel> horarios =
            new LinkedHashMap<>();

    private final List<Agendamento> agendamentos =
            new ArrayList<>();

    /**
     * Cria o serviço de gerenciamento de agendamentos.
     */
    public AgendamentoService() {

    }

    /**
     * Registra uma oferta de horário no cadastro de disponibilidade.
     *
     * @param horario oferta de horário a ser registrada
     * @throws IllegalArgumentException se o horário for nulo
     * @throws IllegalStateException se outra oferta já estiver
     *         registrada para o mesmo estabelecimento e início
     */
    public void registrarHorario(HorarioDisponivel horario) {

        if (horario == null) {
            throw new IllegalArgumentException(
                    "O horário é obrigatório."
            );
        }

        ChaveHorario chave = new ChaveHorario(
                horario.getEstabelecimento(),
                horario.getInicio()
        );

        HorarioDisponivel existente =
                horarios.putIfAbsent(chave, horario);

        if (existente != null && existente != horario) {

            throw new IllegalStateException(
                    "Já existe uma oferta para este horário."
            );
        }
    }
    /**
     * Localiza a oferta oficial correspondente ao horário informado.
     *
     * @param horario representação da oferta que será consultada
     * @return oferta registrada no cadastro
     * @throws IllegalArgumentException se o horário for nulo
     * @throws IllegalStateException se a oferta não estiver cadastrada
     */
    private HorarioDisponivel localizarHorario(
            HorarioDisponivel horario) {

        if (horario == null) {
            throw new IllegalArgumentException(
                    "O horário é obrigatório."
            );
        }

        ChaveHorario chave = new ChaveHorario(
                horario.getEstabelecimento(),
                horario.getInicio()
        );

        HorarioDisponivel registrado = horarios.get(chave);

        if (registrado == null) {
            throw new IllegalStateException(
                    "O horário precisa estar cadastrado."
            );
        }

        return registrado;
    }

    /**
     * Consulta a quantidade de vagas restantes na oferta registrada.
     *  PENDENTE, CONFIRMADO e CONCLUIDO ocupam vagas.
     *  CANCELADO não ocupa capacidade.
     * @param horario horário que será consultado
     * @return quantidade de vagas disponíveis
     * @throws IllegalArgumentException se o horário for nulo
     * @throws IllegalStateException se a oferta não estiver cadastrada
     */
    public int consultarVagas(HorarioDisponivel horario) {

        horario = localizarHorario(horario);

        if (horario.isBloqueado()) {
            return 0;
        }

        int vagasOcupadas = 0;

        for (Agendamento agendamento : agendamentos) {

            if (agendamento.getHorario() == horario) {

                if (agendamento.getStatus()
                        != StatusAgendamento.CANCELADO) {

                    vagasOcupadas++;
                }
            }
        }

        return horario.getCapacidade() - vagasOcupadas;
    }

    /**
     * Registra uma solicitação de agendamento, respeitando a disponibilidade
     * do horário e as regras de negócio do estabelecimento.
     *
     * @param cliente cliente solicitante
     * @param servico serviço escolhido
     * @param horario horário escolhido
     * @return agendamento criado com status PENDENTE
     * @throws IllegalArgumentException se algum argumento for nulo
     * ou se serviço e horário pertencerem a estabelecimentos distintos
     *  @throws IllegalStateException se o horário não estiver cadastrado,
     *   o cliente estiver inativo, não houver vagas disponíveis
     *   ou já existir um agendamento não cancelado para o mesmo
     *   cliente na mesma oferta de horário
     */

    public Agendamento solicitar(
            Cliente cliente,
            Servico servico,
            HorarioDisponivel horario) {
        if (cliente == null || servico == null || horario == null) {
            throw new IllegalArgumentException(
                    "Cliente, serviço e horário são obrigatórios."
            );
        }
        horario = localizarHorario(horario);
        if (!cliente.isAtivo()) {
            throw new IllegalStateException(
                    "Clientes inativos não podem solicitar agendamentos."
            );
        }

        if (servico.getEstabelecimento()
                != horario.getEstabelecimento()) {
            throw new IllegalArgumentException(
                    "O serviço e o horário devem pertencer ao mesmo estabelecimento."
            );
        }

        for (Agendamento agendamento : agendamentos) {

            if (agendamento.getCliente() == cliente
                    && agendamento.getHorario() == horario
                    && agendamento.getStatus()
                    != StatusAgendamento.CANCELADO) {

                throw new IllegalStateException(
                        "Este cliente já possui um agendamento neste horário."
                );
            }
        }

        int vagasDisponiveis = consultarVagas(horario);

        if (vagasDisponiveis <= 0) {
            throw new IllegalStateException(
                    "Não existem vagas disponíveis neste horário."
            );
        }

        Agendamento novoAgendamento =
                new Agendamento(cliente, servico, horario);

        agendamentos.add(novoAgendamento);

        return novoAgendamento;
    }

    /**
     * Retorna a lista de agendamentos registrados.

     * A cópia impede que outras classes alterem
     * diretamente a lista interna do serviço.
     *
     * @return lista de agendamentos
     */
    public List<Agendamento> listarAgendamentos() {
        return new ArrayList<>(agendamentos);
    }


}
