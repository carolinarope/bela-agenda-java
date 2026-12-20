# Bela Agenda | Java

Sistema de gerenciamento de agendamentos, serviços e disponibilidade para profissionais e estabelecimentos do setor de beleza e bem-estar.

**Status:** Em desenvolvimento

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

- Validação e atualização de dados cadastrais.
- Modelagem de serviços, preços e duração.
- Controle de horários e disponibilidade.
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

## Arquitetura

A aplicação utiliza uma estrutura em camadas, com separação de responsabilidades entre entidades de domínio e serviços de negócio.

```text
src/
├── main/java/br/com/belaagenda/
│   ├── model/
│   ├── service/
│   ├── util/
│   └── BelaAgenda.java
│
└── test/java/br/com/belaagenda/
    └── service/
        └── AgendamentoServiceTest.java
```

Entre os recursos utilizados estão Java Collections, Enum, BigDecimal, LocalDateTime, tratamento de exceções e validação de dados.

## UX/UI Design

O planejamento das interfaces foi desenvolvido no Figma,
considerando as regras de negócio, os fluxos de navegação
e os princípios de usabilidade e acessibilidade.

O projeto conta com 14 wireframes, prototipação interativa
e uma identidade visual definida para orientar a futura
implementação em Java Swing.

- [Documentação de UX/UI](docs/ux-ui/Projeto_UX_UI.pdf)
- [Wireframes](docs/ux-ui/Wireframes.pdf)
- [Protótipo no Figma](https://www.figma.com/design/lgpZGskM19VyFGzqvVRrWh/wireframe-belaAgenda)

![Referência visual do dashboard](docs/ux-ui/Dashboard.png)

## Testes unitários e qualidade de software

Para aumentar a confiabilidade das regras de negócio, o Bela Agenda utiliza testes unitários automatizados com JUnit 5 e Maven.

A implementação contempla cenários positivos e negativos, verificando comportamentos esperados e o tratamento de exceções na lógica de agendamento.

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

### Resultado da execução de 15/12/2026

| Testes executados | Falhas | Erros | Ignorados |
|---:|---:|---:|---:|
| 7 | 0 | 0 | 0 |

**BUILD SUCCESS**

### Executando os testes

```bash
mvn test
```

### Recursos utilizados

- `@Test`
- `@BeforeEach`
- `assertEquals()`
- `assertThrows()`

Os testes atuais validam as regras de negócio com dados mantidos em memória.

### Código e implementação

- [Classe AgendamentoServiceTest](src/test/java/br/com/belaagenda/service/AgendamentoServiceTest.java)
- [Pull Request de implementação (#6)](https://github.com/carolinarope/bela-agenda-java/pull/6)

## Documentação

- [Requisitos e regras de negócio](docs/Requisitos.md)
- [Diagrama de classes UML](docs/UML.png)

## Execução

Pré-requisitos: JDK 21 e Maven.

```bash
mvn clean package
java -cp target/classes br.com.belaagenda.BelaAgenda
```

A versão atual demonstra as regras de agendamento e disponibilidade utilizando dados mantidos em memória.

## Roadmap

- [x] Modelagem de domínio e regras de negócio
- [x] Testes unitários iniciais com JUnit 5
- [ ] UX/UI Design e prototipagem
- [ ] Interface desktop com Java Swing
- [ ] Persistência com MySQL
- [ ] Integração contínua (CI)
- [ ] Evolução para API REST com Spring Boot

## Autoria

Carolina Rodrigues — Idealizadora e desenvolvedora do Bela Agenda.