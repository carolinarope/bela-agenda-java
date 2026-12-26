# Bela Agenda | Java

Sistema de gerenciamento de agendamentos, serviços e disponibilidade para profissionais e estabelecimentos do setor de beleza e bem-estar.

**Status:** Em desenvolvimento — núcleo de agendamentos implementado e projeto de UX/UI concluído; preparação para Java Swing.

## Sobre o projeto

O Bela Agenda nasceu da necessidade de simplificar a organização de atendimentos em negócios que trabalham com horários agendados.

A utilização de agendas manuais, planilhas e mensagens dispersas pode dificultar o controle da disponibilidade, provocar conflitos de horários e comprometer o acompanhamento dos atendimentos.

A proposta do Bela Agenda é centralizar essas operações em uma aplicação que respeite as regras de negócio e facilite a gestão dos serviços prestados.

## Diferenciais

- **Controle de capacidade:** gerenciamento da quantidade de atendimentos disponíveis por horário.
- **Ciclo de vida dos agendamentos:** acompanhamento das solicitações desde a confirmação até a conclusão ou o cancelamento.
- **Consistência dos dados:** validação das informações e aplicação de regras de negócio.
- **Preservação do histórico:** manutenção dos registros, inclusive após cancelamentos.
- **Arquitetura evolutiva:** separação entre domínio e serviços, facilitando a futura integração com interfaces gráficas, banco de dados e API REST.
- **Qualidade de software:** testes unitários automatizados para verificar as regras de negócio e identificar possíveis regressões durante a evolução do sistema.

## Funcionalidades implementadas

- Validação e atualização de dados nas entidades de domínio.
- Cadastro de serviços com nome, preço e estabelecimento, sem duração obrigatória.
- Registro de ofertas, controle de capacidade, ocupação, disponibilidade e bloqueio de horários.
- Prevenção de redução de capacidade abaixo da ocupação, preservando o valor anterior em caso de erro.
- Solicitação e gerenciamento de agendamentos.
- Liberação de vagas após cancelamentos.

## Stack tecnológica

| Tecnologia | Aplicação |
|---|---|
| Java 21 | Desenvolvimento da aplicação |
| Maven | Gerenciamento e configuração do projeto |
| POO | Modelagem de domínio e encapsulamento |
| UML | Documentação da estrutura de classes |
| Git | Controle de versão |
| JUnit 5 (5.11.4) | Implementação de testes unitários automatizados |
| Maven Surefire (3.3.1) | Execução dos testes unitários com Maven |
| GitHub | Gerenciamento de issues, branches e pull requests |
| Figma | Planejamento de interfaces, wireframes e prototipação |

## Arquitetura

A aplicação utiliza uma estrutura em camadas, com separação de responsabilidades entre entidades de domínio e serviços de negócio.

```text
src/
├── main/java/br/com/belaagenda/
│   ├── model/
│   ├── repository/
│   ├── service/
│   └── BelaAgenda.java
│
└── test/java/br/com/belaagenda/
    └── service/
        ├── AgendamentoServiceTest.java
        └── ArquiteturaTest.java
```

O serviço recebe `HorarioRepository` pelo construtor. A implementação em memória preserva a oferta original por estabelecimento e início. [Decisões e diagramas UML](docs/uml/README.md).

A entidade `HorarioDisponivel` mantém os agendamentos vinculados à oferta e calcula sua ocupação e disponibilidade. `AgendamentoService` centraliza o registro e a localização das ofertas por estabelecimento e início, delegando as operações à oferta registrada. `BelaAgenda.java` demonstra o fluxo no console; os cadastros compartilhados e a camada de apresentação Swing ainda serão implementados.

Entre os recursos utilizados estão Java Collections, Enum, BigDecimal, LocalDateTime, tratamento de exceções e validação de dados.

## UX/UI Design

O planejamento das interfaces foi desenvolvido no Figma,
considerando as regras de negócio, os fluxos de navegação
e os princípios de usabilidade e acessibilidade.

O projeto conta com 14 wireframes, prototipação interativa
e uma identidade visual definida para orientar a futura
implementação em Java Swing.

- [Documentação de UX/UI e acessibilidade](docs/ux-ui/BelaAgenda_Etapa2_Projeto_UX_UI.pdf)
- [Arquivo editável e wireframes no Figma](https://www.figma.com/design/lgpZGskM19VyFGzqvVRrWh/wireframe-belaAgenda?node-id=0-1)
- [Protótipo interativo no Figma](https://www.figma.com/proto/lgpZGskM19VyFGzqvVRrWh/wireframe-belaAgenda?node-id=1-5218&page-id=0%3A1&starting-point-node-id=1%3A5218)

![Referência visual do dashboard — protótipo, não interface implementada](docs/ux-ui/Bela_Agenda_Identidade-Visual.png)

A identidade visual utiliza o violeta principal `#5925A9`, o violeta alternativo `#4E359D`, superfícies claras e tipografia Geist. A navegação foi conferida manualmente no protótipo; os comportamentos de acessibilidade e a integração com dados serão validados na versão Swing.

## Testes unitários e qualidade de software

Para aumentar a confiabilidade das regras de negócio, o Bela Agenda utiliza testes unitários automatizados com JUnit 5 e Maven.

A suíte tem **29 testes**. `ArquiteturaTest` cobre seis cenários de repositório e edição de serviços. A classe `AgendamentoServiceTest` contém **23 testes automatizados**, incluindo oito cenários adicionados na [Issue #4](https://github.com/carolinarope/bela-agenda-java/issues/4). A implementação contempla cenários positivos e negativos, verificando comportamentos esperados e o tratamento de exceções na lógica de agendamento.

### Cenários implementados

| Cenário | Comportamento validado |
|---|---|
| Disponibilidade inicial | Retorna as duas vagas disponíveis |
| Novo agendamento | Ocupa uma vaga |
| Status inicial | Cria agendamento com status PENDENTE |
| Cancelamento | Libera a vaga |
| Horário bloqueado | Impede o agendamento |
| Horário lotado | Recusa novo agendamento e mantém zero vagas |
| Cliente inativo | Impede o agendamento |
| Agendamento duplicado | Impede duas solicitações ativas para o mesmo cliente e oferta |
| Clientes homônimos | Permite agendamentos de clientes distintos |
| Novo pedido após cancelamento | Permite nova solicitação |
| Identidade da oferta | Contabiliza vagas de representações da mesma oferta |
| Oferta duplicada | Impede cadastro duplicado de horário |
| Capacidade da oferta | Respeita a capacidade da oferta registrada |
| Bloqueio da oferta | Respeita o bloqueio da oferta registrada |
| Duplicidade com cópia do horário | Impede duplicidade mesmo com outra representação da oferta |
| Redução abaixo da ocupação | Recusa a alteração e preserva a capacidade e as vagas anteriores |
| Redução até a ocupação | Permite a nova capacidade igual ao número de vagas ocupadas |
| Aumento de capacidade | Amplia as vagas disponíveis sem perder a ocupação |
| Capacidade zero ou negativa | Recusa valores inválidos e mantém a capacidade anterior |
| Redução após cancelamento | Permite redução quando a ocupação restante é compatível |
| Ocupação em horário bloqueado | Preserva a ocupação ao validar uma redução, mesmo com zero vagas disponíveis |
| Alteração por representação equivalente | Altera a capacidade da oferta registrada, não a da cópia |
| Agendamento concluído | Continua ocupando uma vaga para fins de capacidade da oferta |

### Validação

Em 26/12/2026, os 29 testes passaram com Java 21 e JUnit Platform Console. A execução desta revisão pelo Maven e pelo NetBeans ainda precisa ser confirmada.

### Histórico

Em 22/12/2026, o [PR #10](https://github.com/carolinarope/bela-agenda-java/pull/10) foi integrado à branch `main`, com oito novos testes e relato de execução dos testes e regressões com Maven e JUnit pela autora. A suíte versionada passou de 15 para 23 testes. O resultado de uma nova execução pode ser conferido com o comando abaixo; a integração contínua ainda está planejada.

### Executando os testes

```bash
mvn clean test
```

### Recursos utilizados

- `@Test`
- `@BeforeEach`
- `assertEquals()`
- `assertThrows()`

Os testes atuais validam as regras de negócio com dados mantidos em memória.

### Código e implementação

- [Classe AgendamentoServiceTest](src/test/java/br/com/belaagenda/service/AgendamentoServiceTest.java)
- [Configuração e testes iniciais — PR #6](https://github.com/carolinarope/bela-agenda-java/pull/6)
- [Correção de agendamentos duplicados — PR #7](https://github.com/carolinarope/bela-agenda-java/pull/7)
- [Identidade consistente das ofertas de horário — PR #8](https://github.com/carolinarope/bela-agenda-java/pull/8)
- [Controle de capacidade — Issue #4](https://github.com/carolinarope/bela-agenda-java/issues/4) e [PR #10](https://github.com/carolinarope/bela-agenda-java/pull/10)

## Documentação

- [Requisitos e regras de negócio](docs/Requisitos.md)
- [Modelagem UML atual e decisões de arquitetura](docs/uml/README.md)
- [Diagrama inicial, mantido como histórico](docs/UML.png)

## Execução

Pré-requisitos: JDK 21 e Maven.

```bash
mvn clean package
java -cp target/classes br.com.belaagenda.BelaAgenda
```

A versão atual demonstra as regras de agendamento e disponibilidade utilizando dados mantidos em memória.

## Limitações conhecidas

- A versão atual é executada em console e mantém dados em memória.
- Os cadastros compartilhados, as telas e suas integrações ainda serão implementados.
- A identidade dos clientes e estabelecimentos depende das instâncias do protótipo em memória; a identificação persistente e a integração com MySQL ainda serão implementadas.
- A aplicação não calcula automaticamente conflitos entre ofertas com inícios distintos. Os registros cancelados são mantidos em memória, mas ainda não há persistência nem versões históricas dos dados cadastrais.

## Roadmap

- [x] Modelagem de domínio e regras de negócio
- [x] Testes unitários iniciais com JUnit 5 e correções de duplicidade, identidade das ofertas e capacidade
- [x] UX/UI Design e prototipagem
- [x] Remoção da duração obrigatória — [Issue #11](https://github.com/carolinarope/bela-agenda-java/issues/11)
- [ ] Estrutura Swing e navegação — [#12](https://github.com/carolinarope/bela-agenda-java/issues/12) e [#13](https://github.com/carolinarope/bela-agenda-java/issues/13)
- [ ] Cadastros e disponibilidade — [#14](https://github.com/carolinarope/bela-agenda-java/issues/14), [#15](https://github.com/carolinarope/bela-agenda-java/issues/15), [#16](https://github.com/carolinarope/bela-agenda-java/issues/16) e [#17](https://github.com/carolinarope/bela-agenda-java/issues/17)
- [ ] Agendamentos, agenda e estados — [#18](https://github.com/carolinarope/bela-agenda-java/issues/18), [#19](https://github.com/carolinarope/bela-agenda-java/issues/19) e [#20](https://github.com/carolinarope/bela-agenda-java/issues/20)
- [ ] Validação de integração, usabilidade e entrega — [#21](https://github.com/carolinarope/bela-agenda-java/issues/21)
- [ ] Persistência com MySQL e JDBC
- [ ] Integração contínua (CI)
- [ ] Evolução para API REST com Spring Boot

## Autoria

Carolina Rodrigues — Idealizadora e desenvolvedora do Bela Agenda.