package br.com.belaagenda.model;

import java.math.BigDecimal;

/**
 * Representa um serviço oferecido por um estabelecimento.
 */
public class Servico {

    private Long id;

    private String nome;

    private BigDecimal preco;


    private Estabelecimento estabelecimento;

    /**
     * Cria um serviço vinculado a um estabelecimento.
     *
     * @param nome nome do serviço
     * @param preco preço do serviço
     * @param estabelecimento estabelecimento responsável
     * @throws IllegalArgumentException se nome, preço ou estabelecimento forem inválidos
     */
    public Servico(
            String nome,
            BigDecimal preco,
            Estabelecimento estabelecimento) {
        this.nome = validarNome(nome);
        this.preco = validarPreco(preco);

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
     * @throws IllegalArgumentException se nome ou preço forem inválidos
     */
    public void atualizarDados(
            String nome,
            BigDecimal preco) {
        String novoNome = validarNome(nome);
        BigDecimal novoPreco = validarPreco(preco);

        this.nome = novoNome;
        this.preco = novoPreco;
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
     * Consulta estabelecimento vinculado.
     *
     * @return estabelecimento vinculado
     */
    public Estabelecimento getEstabelecimento() {
        return estabelecimento;
    }
}
