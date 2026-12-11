package br.com.belaagenda.model;

/**
 * Registra uma solicitação de atendimento e controla suas transições de estado.
 */
public class Agendamento {

    private Long id;

    private Cliente cliente;

    private Servico servico;

    private HorarioDisponivel horario;

    private StatusAgendamento status;

    /**
     * Cria um agendamento.
     *
     * O agendamento começa sempre como PENDENTE.
     *
     * @param cliente cliente solicitante
     * @param servico serviço escolhido
     * @param horario horário escolhido
     * @throws IllegalArgumentException se cliente, serviço ou horário forem nulos
     */
    public Agendamento(
            Cliente cliente,
            Servico servico,
            HorarioDisponivel horario) {
        if (cliente == null) {
            throw new IllegalArgumentException(
                    "O cliente é obrigatório."
            );
        }

        if (servico == null) {
            throw new IllegalArgumentException(
                    "O serviço é obrigatório."
            );
        }

        if (horario == null) {
            throw new IllegalArgumentException(
                    "O horário é obrigatório."
            );
        }

        this.cliente = cliente;
        this.servico = servico;
        this.horario = horario;

        this.status = StatusAgendamento.PENDENTE;
    }

    /**
     * Confirma uma solicitação pendente.
     * @throws IllegalStateException se o agendamento não estiver pendente
     */
    public void confirmar() {
        if (this.status != StatusAgendamento.PENDENTE) {
            throw new IllegalStateException(
                    "Somente agendamentos pendentes podem ser confirmados."
            );
        }

        this.status = StatusAgendamento.CONFIRMADO;
    }

    /**
     * Cancela um agendamento pendente ou confirmado.
     * @throws IllegalStateException se o agendamento não estiver pendente ou confirmado
     */
    public void cancelar() {
        if (this.status != StatusAgendamento.PENDENTE
                && this.status != StatusAgendamento.CONFIRMADO) {
            throw new IllegalStateException(
                    "Este agendamento não pode ser cancelado."
            );
        }

        this.status = StatusAgendamento.CANCELADO;
    }

    /**
     * Registra a conclusão do atendimento.
     * @throws IllegalStateException se o agendamento não estiver confirmado
     */
    public void concluir() {
        if (this.status != StatusAgendamento.CONFIRMADO) {
            throw new IllegalStateException(
                    "Somente agendamentos confirmados podem ser concluídos."
            );
        }

        this.status = StatusAgendamento.CONCLUIDO;
    }

    /**
     * Retorna o identificador reservado à persistência.
     *
     * @return identificador reservado à persistência; nulo no protótipo
     */
    public Long getId() {
        return id;
    }

    /**
     * Consulta cliente solicitante.
     *
     * @return cliente solicitante
     */
    public Cliente getCliente() {
        return cliente;
    }

    /**
     * Consulta serviço escolhido.
     *
     * @return serviço escolhido
     */
    public Servico getServico() {
        return servico;
    }

    /**
     * Consulta oferta de horário escolhida.
     *
     * @return oferta de horário escolhida
     */
    public HorarioDisponivel getHorario() {
        return horario;
    }

    /**
     * Consulta estado atual do agendamento.
     *
     * @return estado atual do agendamento
     */
    public StatusAgendamento getStatus() {
        return status;
    }
}
