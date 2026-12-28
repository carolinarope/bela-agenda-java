# Bela Agenda

Sistema desktop para gerenciamento de clientes, serviços, horários e atendimentos em estabelecimentos de beleza e bem-estar.

**Java 21 · Maven · JUnit 5 · UML · Figma**

**Em desenvolvimento.** As regras de agendamento funcionam no console, com dados em memória. A interface foi prototipada no Figma e será implementada em Java Swing.

![Protótipo do painel diário do Bela Agenda](docs/ux-ui/Bela_Agenda_Identidade-Visual.png)

*Referência visual da interface planejada para Java Swing.*

## Sobre o projeto

O Bela Agenda é desenvolvido como Projeto Integrador do curso Técnico em Desenvolvimento de Sistemas do Senac. A proposta é reunir informações que costumam ficar distribuídas entre agendas manuais, planilhas e mensagens, facilitando a organização dos atendimentos e a consulta de vagas.

## Funcionalidades

- Validação de dados de clientes, serviços e estabelecimentos.
- Controle de capacidade, ocupação e disponibilidade por horário.
- Bloqueio e desbloqueio de horários.
- Prevenção de agendamentos duplicados.
- Confirmação, conclusão e cancelamento de atendimentos.
- Liberação de vagas após cancelamentos, com preservação dos registros durante a sessão.

### Exemplo de regra de negócio

Um estabelecimento oferece três vagas para as 9h. Com duas vagas ocupadas, é possível reduzir a capacidade para duas. Se a equipe tentar reduzi-la para uma, o sistema recusa a alteração e mantém a capacidade anterior.

## Tecnologias

| Tecnologia | Aplicação |
|---|---|
| Java 21 | Desenvolvimento e regras de negócio |
| Maven | Dependências e construção do projeto |
| JUnit 5 | Testes automatizados |
| UML | Modelagem do sistema |
| Figma | Wireframes e prototipação |

## Organização do código

As classes de domínio representam os elementos do estabelecimento e suas regras de negócio.

O `AgendamentoService` coordena as solicitações, localiza os horários cadastrados e encaminha as operações para a oferta correspondente. A classe `HorarioDisponivel` controla a ocupação, a capacidade e a disponibilidade de cada horário.

## Testes automatizados

Os **23 testes com JUnit 5** abrangem cenários como agendamentos de clientes homônimos, tentativas de reserva duplicada, cancelamentos, bloqueios e preservação da capacidade após alterações inválidas.

[Consultar testes automatizados](src/test/java/br/com/belaagenda/service/AgendamentoServiceTest.java)

## UX/UI e documentação

O planejamento das interfaces inclui 14 wireframes, protótipo interativo, identidade visual e considerações de usabilidade e acessibilidade.

- [Requisitos e regras de negócio](docs/Requisitos.md)
- [Diagrama de classes inicial](docs/UML.png) — representa a primeira versão do projeto.
- [Documentação de UX/UI e acessibilidade](docs/ux-ui/BelaAgenda_Etapa2_Projeto_UX_UI.pdf)
- [Arquivo editável e wireframes no Figma](https://www.figma.com/design/lgpZGskM19VyFGzqvVRrWh/wireframe-belaAgenda?node-id=0-1)
- [Protótipo interativo no Figma](https://www.figma.com/proto/lgpZGskM19VyFGzqvVRrWh/wireframe-belaAgenda?node-id=1-5218&page-id=0%3A1&starting-point-node-id=1%3A5218)

## Como executar

Com o JDK 21 e o Maven instalados, abra o terminal na pasta que contém o `pom.xml`.

### Executar a aplicação

```bash
mvn clean package
java -cp target/classes br.com.belaagenda.BelaAgenda
```

### Executar os testes

```bash
mvn clean test
```

## Estado atual e próximos passos

O controle de disponibilidade considera a capacidade de cada horário. O sistema ainda não calcula sobreposições entre atendimentos com horários de início diferentes.

As próximas etapas incluem:

- Revisão da duração obrigatória dos serviços.
- Atualização da modelagem UML.
- Implementação das interfaces em Java Swing.
- Persistência de dados com MySQL e JDBC.

[Consultar planejamento e issues](https://github.com/carolinarope/bela-agenda-java/issues)
