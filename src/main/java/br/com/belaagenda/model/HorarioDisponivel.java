package br.com.belaagenda.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
/**
 * Representa uma oferta de horário com capacidade e possibilidade de bloqueio.
 */
public class HorarioDisponivel {

    private Long id;

    private LocalDateTime inicio;

    private int capacidade;

    private boolean bloqueado = false;

    private Estabelecimento estabelecimento;
    private final List<Agendamento> agendamentos =
            new ArrayList<>();
    /**
     * Cria um horário disponível.
     *
     * @param inicio data e hora do horário
     * @param capacidade quantidade máxima de atendimentos
     * @param estabelecimento estabelecimento responsável
     * @throws IllegalArgumentException se início, capacidade ou estabelecimento forem inválidos
     */
    public HorarioDisponivel(
            LocalDateTime inicio,
            int capacidade,
            Estabelecimento estabelecimento) {
        this.inicio = validarInicio(inicio);
        this.capacidade = validarCapacidade(capacidade);

        if (estabelecimento == null) {
            throw new IllegalArgumentException(
                "O estabelecimento é obrigatório."
            );
        }

        this.estabelecimento = estabelecimento;
    }

    /**
     * Bloqueia o horário.
     */
    public void bloquear() {
        this.bloqueado = true;
    }


    /**
     * Desbloqueia o horário.
     */
    public void desbloquear() {
        this.bloqueado = false;
    }


    /**
     * Altera a capacidade do horário, respeitando a
     * quantidade de vagas atualmente ocupadas.
     *
     * @param capacidade nova capacidade
     * @throws IllegalArgumentException se a capacidade
     *         não for positiva
     * @throws IllegalStateException se a nova capacidade
     *         for inferior à ocupação existente
     */
    public void alterarCapacidade(int capacidade) {

        validarCapacidade(capacidade);

        int ocupacao = consultarOcupacao();

        if (capacidade < ocupacao) {

            throw new IllegalStateException(
                    "A capacidade não pode ser inferior "
                            + "à quantidade de vagas ocupadas."
            );
        }

        this.capacidade = capacidade;
    }

    /**
     * Verifica se a data e hora foram informadas.
     */
    private LocalDateTime validarInicio(LocalDateTime inicio) {
        if (inicio == null) {
            throw new IllegalArgumentException(
                "A data e o horário são obrigatórios."
            );
        }

        return inicio;
    }

    /**
     * Verifica se a capacidade é positiva.
     */
    private int validarCapacidade(int capacidade) {
        if (capacidade <= 0) {
            throw new IllegalArgumentException(
                "A capacidade deve ser maior que zero."
            );
        }

        return capacidade;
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
     * Consulta data e hora de início da oferta.
     *
     * @return data e hora de início da oferta
     */
    public LocalDateTime getInicio() {
        return inicio;
    }


    /**
     * Consulta capacidade configurada.
     *
     * @return capacidade configurada
     */
    public int getCapacidade() {
        return capacidade;
    }


    /**
     * Indica se a oferta está bloqueada.
     *
     * @return true se a oferta estiver bloqueada
     */
    public boolean isBloqueado() {
        return bloqueado;
    }


    /**
     * Consulta estabelecimento vinculado.
     *
     * @return estabelecimento vinculado
     */
    public Estabelecimento getEstabelecimento() {
        return estabelecimento;
    }


    /**
     * Consulta a quantidade de vagas ocupadas no horário.
     *
     * Agendamentos pendentes, confirmados e concluídos
     * ocupam vagas. Agendamentos cancelados não ocupam.
     *
     * @return quantidade de vagas ocupadas
     */
    public int consultarOcupacao() {

        int ocupacao = 0;

        for (Agendamento agendamento : agendamentos) {

            if (agendamento.getStatus()
                    != StatusAgendamento.CANCELADO) {

                ocupacao++;
            }
        }

        return ocupacao;
    }
    /**
     * Consulta a quantidade de vagas disponíveis.
     *
     * Horários bloqueados não oferecem vagas,
     * independentemente da capacidade configurada.
     *
     * @return quantidade de vagas disponíveis
     */
    public int consultarVagas() {

        if (bloqueado) {
            return 0;
        }

        return capacidade - consultarOcupacao();
    }


    /**
     * Registra uma solicitação de agendamento
     * nesta oferta de horário.
     *
     * @param cliente cliente solicitante
     * @param servico serviço escolhido
     * @return novo agendamento com status PENDENTE
     * @throws IllegalArgumentException se os dados forem
     *         inválidos ou os estabelecimentos incompatíveis
     * @throws IllegalStateException se a solicitação
     *         violar uma regra de negócio
     */
    public Agendamento solicitar(
            Cliente cliente,
            Servico servico) {

        if (cliente == null || servico == null) {

            throw new IllegalArgumentException(
                    "Cliente e serviço são obrigatórios."
            );
        }

        if (!cliente.isAtivo()) {

            throw new IllegalStateException(
                    "Clientes inativos não podem solicitar agendamentos."
            );
        }

        if (servico.getEstabelecimento() != estabelecimento) {

            throw new IllegalArgumentException(
                    "O serviço e o horário devem pertencer "
                            + "ao mesmo estabelecimento."
            );
        }

        for (Agendamento agendamento : agendamentos) {

            if (agendamento.getCliente() == cliente
                    && agendamento.getStatus()
                    != StatusAgendamento.CANCELADO) {

                throw new IllegalStateException(
                        "Este cliente já possui um agendamento neste horário."
                );
            }
        }

        if (consultarVagas() <= 0) {

            throw new IllegalStateException(
                    "Não existem vagas disponíveis neste horário."
            );
        }

        Agendamento agendamento =
                new Agendamento(cliente, servico, this);

        agendamentos.add(agendamento);

        return agendamento;
    }


    /**
     * Retorna os agendamentos vinculados ao horário.
     *
     * A cópia protege a coleção interna contra
     * adições ou remoções externas.
     *
     * @return lista dos agendamentos registrados
     */
    public List<Agendamento> listarAgendamentos() {

        return List.copyOf(agendamentos);
    }


}
