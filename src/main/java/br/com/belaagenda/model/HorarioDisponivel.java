package br.com.belaagenda.model;

import java.time.LocalDateTime;

/**
 * Representa uma oferta de horário com capacidade e possibilidade de bloqueio.
 */
public class HorarioDisponivel {

    private Long id;

    private LocalDateTime inicio;

    private int capacidade;

    private boolean bloqueado = false;

    private Estabelecimento estabelecimento;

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
     * Altera a capacidade do horário.
     *
     * @param capacidade nova capacidade
     * @throws IllegalArgumentException se a capacidade for menor ou igual a zero
     */
    public void alterarCapacidade(int capacidade) {
        this.capacidade = validarCapacidade(capacidade);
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
}
