package br.com.belaagenda.service;

import br.com.belaagenda.model.Agendamento;
import br.com.belaagenda.model.Cliente;
import br.com.belaagenda.model.HorarioDisponivel;
import br.com.belaagenda.model.Servico;
import br.com.belaagenda.model.StatusAgendamento;

import java.util.ArrayList;
import java.util.List;

/**
 * Coordena as solicitações e a disponibilidade em memória. Cada oferta deve ser reutilizada como a mesma instância neste protótipo.
 */
public class AgendamentoService {

    private final List<Agendamento> agendamentos =
            new ArrayList<>();

    /**
     * Cria o serviço de gerenciamento de agendamentos.
     */
    public AgendamentoService() {
    }

    /**
     * Consulta a quantidade de vagas restantes.

     * PENDENTE, CONFIRMADO e CONCLUIDO
     * são considerados como vagas utilizadas.

     * CANCELADO não ocupa capacidade.
     * @param horario horário que será consultado
     * @return quantidade de vagas disponíveis
     * @throws IllegalArgumentException se o horário for nulo
     */
    public int consultarVagas(HorarioDisponivel horario) {
        if (horario == null) {
            throw new IllegalArgumentException(
                    "O horário é obrigatório."
            );
        }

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
     *         ou se serviço e horário pertencerem a estabelecimentos distintos
     * @throws IllegalStateException se o cliente estiver inativo,
     *         não houver vagas disponíveis ou já existir um agendamento
     *         não cancelado para o mesmo cliente na mesma oferta de horário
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
