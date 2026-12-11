package br.com.belaagenda.model;

import java.math.BigDecimal;

/**
 * Representa um serviço oferecido por um estabelecimento.
 */
public class Servico {

    private Long id;

    private String nome;

    private BigDecimal preco;

    private int duracaoMinutos;

    private Estabelecimento estabelecimento;

    /**
     * Cria um serviço vinculado a um estabelecimento.
     *
     * @param nome nome do serviço
     * @param preco preço do serviço
     * @param duracaoMinutos duração em minutos
     * @param estabelecimento estabelecimento responsável
     * @throws IllegalArgumentException se nome, preço, duração ou estabelecimento forem inválidos
     */
    public Servico(
            String nome,
            BigDecimal preco,
            int duracaoMinutos,
            Estabelecimento estabelecimento) {
        this.nome = validarNome(nome);
        this.preco = validarPreco(preco);
        this.duracaoMinutos = validarDuracao(duracaoMinutos);

        if (estabelecimento == null) {
            throw new IllegalArgumentException(
                "O estabelecimento é obrigatório."
            );
        }

        this.estabelecimento = estabelecimento;
    }

    /**
     * Atualiza os dados do serviço.
     * @param nome novo nome
     * @param preco novo preço
     * @param duracaoMinutos nova duração em minutos
     * @throws IllegalArgumentException se nome, preço ou duração forem inválidos
     */
    public void atualizarDados(
            String nome,
            BigDecimal preco,
            int duracaoMinutos) {
        String novoNome = validarNome(nome);
        BigDecimal novoPreco = validarPreco(preco);
        int novaDuracao = validarDuracao(duracaoMinutos);

        this.nome = novoNome;
        this.preco = novoPreco;
        this.duracaoMinutos = novaDuracao;
    }

    /**
     * Verifica se o nome foi informado.
     */
    private String validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                "O nome do serviço é obrigatório."
            );
        }

        return nome.trim();
    }

    /**
     * Verifica se o preço foi informado e não é negativo.
     */
    private BigDecimal validarPreco(BigDecimal preco) {
        if (preco == null || preco.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                "O preço não pode ser nulo ou negativo."
            );
        }

        return preco;
    }

    /**
     * Verifica se a duração é maior que zero.
     */
    private int validarDuracao(int duracaoMinutos) {
        if (duracaoMinutos <= 0) {
            throw new IllegalArgumentException(
                "A duração deve ser maior que zero."
            );
        }

        return duracaoMinutos;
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
     * Consulta nome cadastrado.
     *
     * @return nome cadastrado
     */
    public String getNome() {
        return nome;
    }

    /**
     * Consulta preço do serviço.
     *
     * @return preço do serviço
     */
    public BigDecimal getPreco() {
        return preco;
    }

    /**
     * Consulta duração do serviço em minutos.
     *
     * @return duração do serviço em minutos
     */
    public int getDuracaoMinutos() {
        return duracaoMinutos;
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
