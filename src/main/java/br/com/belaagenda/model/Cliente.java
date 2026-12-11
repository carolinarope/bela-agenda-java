package br.com.belaagenda.model;

/**
 * Representa o cadastro de uma pessoa atendida pelo estabelecimento.
 */
public class Cliente {

    private Long id;
    private String nome;
    private String telefone;
    private String email;
    private boolean ativo = true;

    /**
     * Cria um cliente com os dados obrigatórios.
     *
     * @param nome nome do cliente
     * @param telefone telefone do cliente
     * @param email e-mail do cliente
     * @throws IllegalArgumentException se nome, telefone ou e-mail forem inválidos
     */
    public Cliente(String nome, String telefone, String email) {
        this.nome = validarNome(nome);
        this.telefone = validarTelefone(telefone);
        this.email = validarEmail(email);
    }

    /**
     * Atualiza os dados cadastrais do cliente.
     *
     * Primeiro valida todos os dados.
     * Somente depois realiza as alterações.
     *
     * @param nome novo nome
     * @param telefone novo telefone
     * @param email novo e-mail
     * @throws IllegalArgumentException se algum dado cadastral for inválido
     */
    public void atualizarDados(String nome, String telefone, String email) {
        String novoNome = validarNome(nome);
        String novoTelefone = validarTelefone(telefone);
        String novoEmail = validarEmail(email);

        this.nome = novoNome;
        this.telefone = novoTelefone;
        this.email = novoEmail;
    }

    /**
     * Inativa o cadastro do cliente.
     */
    public void inativar() {
        this.ativo = false;
    }

    /**
     * Reativa o cadastro do cliente.
     */
    public void reativar() {
        this.ativo = true;
    }

    /**
     * Valida e normaliza o nome.
     *
     * @param nome nome recebido
     * @return nome validado
     */
    private String validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                    "O nome do cliente é obrigatório."
            );
        }

        String nomeNormalizado = nome.trim();

        boolean nomeValido =
                nomeNormalizado.matches("(?=.*\\p{L})[\\p{L} '-]+");

        if (!nomeValido) {
            throw new IllegalArgumentException(
                    "O nome deve conter apenas letras, espaços, hífen ou apóstrofo."
            );
        }

        return nomeNormalizado;
    }

    /**
     * Valida e normaliza o telefone brasileiro.
     *
     * @param telefone telefone recebido
     * @return telefone normalizado com DDD e formatação
     */
    private String validarTelefone(String telefone) {
        if (telefone == null || telefone.isBlank()) {
            throw new IllegalArgumentException(
                    "O telefone do cliente é obrigatório."
            );
        }

        String telefoneNormalizado = telefone.trim();

        if (!telefoneNormalizado.matches("[0-9() .-]+")) {
            throw new IllegalArgumentException(
                    "O telefone contém caracteres inválidos."
            );
        }

        String somenteNumeros = telefoneNormalizado.replaceAll("[^0-9]", "");

        if (!somenteNumeros.matches("\\d{10,11}")) {
            throw new IllegalArgumentException(
                    "Informe um telefone com DDD e 10 ou 11 dígitos."
            );
        }

        String ddd = somenteNumeros.substring(0, 2);

        if (somenteNumeros.length() == 11) {
            return "(" + ddd + ") "
                    + somenteNumeros.substring(2, 7) + "-"
                    + somenteNumeros.substring(7);
        }

        return "(" + ddd + ") "
                + somenteNumeros.substring(2, 6) + "-"
                + somenteNumeros.substring(6);
    }

    /**
     * Valida e normaliza o e-mail.
     *
     * @param email e-mail recebido
     * @return e-mail normalizado em letras minúsculas
     */
    private String validarEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException(
                    "O e-mail do cliente é obrigatório."
            );
        }

        String emailNormalizado = email.trim().toLowerCase();

        boolean emailValido = emailNormalizado.matches(
                "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
        );

        if (!emailValido) {
            throw new IllegalArgumentException(
                    "Informe um endereço de e-mail válido."
            );
        }

        return emailNormalizado;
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

    /**
     * Consulta e-mail cadastrado.
     *
     * @return e-mail cadastrado
     */
    public String getEmail() {
        return email;
    }

    /**
     * Indica se o cadastro está ativo.
     *
     * @return true se o cadastro estiver ativo
     */
    public boolean isAtivo() {
        return ativo;
    }
}
