package br.com.belaagenda.model;

/**
 * Representa as situações possíveis de um agendamento.
 */
public enum StatusAgendamento {

    /** Solicitação realizada, aguardando confirmação. */
    PENDENTE,

    /** Solicitação aceita pelo estabelecimento. */
    CONFIRMADO,

    /** Agendamento cancelado. */
    CANCELADO,

    /** Atendimento concluído. */
    CONCLUIDO
}
