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

## Arquitetura

A aplicação utiliza uma estrutura em camadas, com separação de responsabilidades entre entidades de domínio e serviços de negócio.

```text
src/main/java/br/com/belaagenda/
├── model/
├── service/
└── BelaAgenda.java
```

Entre os recursos utilizados estão Java Collections, Enum, BigDecimal, LocalDateTime, tratamento de exceções e validação de dados.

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
- [ ] Testes automatizados com JUnit
- [ ] UX/UI Design e prototipagem
- [ ] Interface desktop com Java Swing
- [ ] Persistência com MySQL
- [ ] Integração contínua (CI)
- [ ] Evolução para API REST com Spring Boot

## Autoria

Carolina Rodrigues — Idealizadora e desenvolvedora do Bela Agenda.