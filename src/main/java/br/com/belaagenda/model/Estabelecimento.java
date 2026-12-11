package br.com.belaagenda.model;

/**
 * Representa o estabelecimento responsável pelos serviços e horários.
 */
public class Estabelecimento {

    private Long id;
    private String nome;
    private String telefone;

    /**
     * Cria um estabelecimento.
     *
     * @param nome nome do estabelecimento
     * @param telefone telefone do estabelecimento
     * @throws IllegalArgumentException se nome ou telefone forem inválidos
     */
    public Estabelecimento(String nome, String telefone) {
        this.nome = validarNome(nome);
        this.telefone = validarTelefone(telefone);
    }

    /**
     * Atualiza o nome do estabelecimento.
     *
     * @param nome novo nome
     * @throws IllegalArgumentException se o nome for nulo ou vazio
     */
    public void setNome(String nome) {
        this.nome = validarNome(nome);
    }

    /**
     * Atualiza o telefone do estabelecimento.
     *
     * @param telefone novo telefone
     * @throws IllegalArgumentException se o telefone for inválido
     */
    public void setTelefone(String telefone) {
        this.telefone = validarTelefone(telefone);
    }

    /**
     * Verifica se o nome foi informado.
     *
     * @param nome nome recebido
     * @return nome sem espaços externos
     */
    private String validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                    "O nome do estabelecimento é obrigatório."
            );
        }

        String nomeNormalizado = nome.trim();

        return nomeNormalizado;
    }

    /**
     * Valida e normaliza o telefone.
     *
     * @param telefone telefone recebido
     * @return telefone formatado
     */
    private String validarTelefone(String telefone) {
        if (telefone == null || telefone.isBlank()) {
            throw new IllegalArgumentException(
                    "O telefone do estabelecimento é obrigatório."
            );
        }

        String telefoneNormalizado = telefone.trim();

        if (!telefoneNormalizado.matches("[0-9() .-]+")) {
            throw new IllegalArgumentException(
                    "O telefone do estabelecimento contém caracteres inválidos."
            );
        }

        String somenteNumeros =
                telefoneNormalizado.replaceAll("[^0-9]", "");

        if (!somenteNumeros.matches("\\d{10,11}")) {
            throw new IllegalArgumentException(
                    "Informe um telefone com DDD e 10 ou 11 dígitos."
            );
        }

        if (somenteNumeros.length() == 11) {
            return "(" + somenteNumeros.substring(0, 2)
                    + ") " + somenteNumeros.substring(2, 7)
                    + "-" + somenteNumeros.substring(7);
        }

        return "(" + somenteNumeros.substring(0, 2)
                + ") " + somenteNumeros.substring(2, 6)
                + "-" + somenteNumeros.substring(6);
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
     * Consulta telefone normalizado.
     *
     * @return telefone normalizado
     */
    public String getTelefone() {
        return telefone;
    }
}
