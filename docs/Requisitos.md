# Bela Agenda — Requisitos e regras de negócio

## Objetivo

Organizar os atendimentos de estabelecimentos de beleza. O usuário da aplicação
é a pessoa responsável pela gestão dos clientes, serviços e agendamentos.

## Requisitos funcionais

| ID | Requisito | Critério de aceite |
|---|---|---|
| RF01 | Manter dados de clientes | Validar nome, telefone com DDD e e-mail; permitir homônimos; preservar dados anteriores se a edição falhar. |
| RF02 | Manter estabelecimento e serviços | Vincular cada serviço a um estabelecimento; exigir nome, preço não negativo e duração positiva. |
| RF03 | Ofertar horários | Exigir início e capacidade positiva; impedir ofertas duplicadas para o mesmo estabelecimento e início e impedir redução abaixo da ocupação, preservando a capacidade anterior; horários bloqueados oferecem zero vagas. |
| RF04 | Solicitar agendamento | Criar pedido pendente somente para cliente ativo, estabelecimento compatível, oferta registrada e vaga disponível; impedir duplicidade para o mesmo cliente e oferta quando houver agendamento não cancelado. |
| RF05 | Gerenciar estados e histórico | Confirmar pedidos pendentes, concluir confirmados, cancelar pendentes ou confirmados e liberar a vaga sem excluir o registro. Pendentes, confirmados e concluídos ocupam vagas; cancelados não ocupam. |

## Requisitos não funcionais e evolução

- Separação entre domínio, regras de negócio e apresentação.
- Aplicação desktop Java, com persistência MySQL planejada.
- Interface com navegação clara, acessibilidade e feedback de operações.
- Utilização de dados fictícios nas demonstrações.

## Limitações conhecidas do protótipo

- Os dados são mantidos somente em memória.
- A identificação persistente será implementada com o armazenamento definitivo.
- As ofertas são cadastradas de forma centralizada e identificadas pelo estabelecimento e pela data e hora de início. A consulta e o agendamento utilizam a oferta registrada.
- A correção que impede reduzir a capacidade abaixo da ocupação foi integrada à `main` no [PR #10](https://github.com/carolinarope/bela-agenda-java/pull/10), encerrando a [Issue #4](https://github.com/carolinarope/bela-agenda-java/issues/4). Foram adicionados oito cenários, totalizando 23 testes versionados em `AgendamentoServiceTest`.
- O projeto de UX/UI foi concluído, mas as interfaces gráficas ainda não foram implementadas.
- O protótipo de interfaces não prevê duração fixa do serviço; o domínio Java ainda exige duração positiva (RF02). A adequação está prevista na [Issue #11](https://github.com/carolinarope/bela-agenda-java/issues/11). Até sua implementação, o RF02 descreve a regra vigente no código.
- A aplicação ainda não calcula automaticamente conflitos entre ofertas com horários iniciais distintos.
- A persistência com MySQL será desenvolvida posteriormente.

## Rastreabilidade — domínio, testes e interfaces planejadas

| Requisito | Código atual | Evidência de testes existente | Implementação de interface |
|---|---|---|---|
| RF01 | `Cliente` | Cliente inativo e homônimos em `AgendamentoServiceTest`; testes cadastrais específicos pendentes | Clientes e formulário — #14 |
| RF02 | `Servico`, `Estabelecimento` | Utilização dos objetos na preparação dos testes; testes específicos de cadastro pendentes | Serviços e estabelecimento — #15 e #16; revisão da duração — #11 |
| RF03 | `HorarioDisponivel`, `AgendamentoService` | Disponibilidade, bloqueio, duplicidade de oferta, redução e aumento de capacidade | Disponibilidade e formulário de horário — #17 |
| RF04 | `AgendamentoService`, `HorarioDisponivel`, `Agendamento` | Pedido pendente, cliente inativo, lotação, duplicidade e identidade da oferta | Novo agendamento — #18 |
| RF05 | `Agendamento`, `StatusAgendamento`, `HorarioDisponivel` | Cancelamento, liberação de vagas, novo pedido após cancelamento e ocupação de concluídos; testes de transições inválidas planejados | Agenda diária e semanal, detalhes e ações — #19 e #20 |

A base de navegação está planejada nas issues #12 e #13. A validação integrada e os testes manuais das interfaces são planejados na issue #21. A matriz descreve evidências existentes e trabalho futuro, não certifica cobertura completa dos requisitos.

## Decisões e limitações para a implementação Swing

- As telas deverão compartilhar as mesmas instâncias de clientes, serviços, estabelecimento e ofertas em memória, preservando a identidade dos objetos usada nas regras atuais.
- A listagem de ofertas e o gerenciamento compartilhado de clientes e serviços serão implementados junto às respectivas funcionalidades.
- A alteração de capacidade e o bloqueio/desbloqueio já existem no domínio. A edição de início de uma oferta exige uma decisão de negócio sobre reagendamento e identidade; não faz parte das regras já implementadas.
- A manutenção do histórico atualmente se refere à retenção dos registros em memória, não a uma versão imutável de preços ou dados cadastrais.

## Cenários de diagnóstico para validação futura das telas

| Situação | Verificação | Comportamento esperado do domínio |
|---|---|---|
| Cliente não consegue agendar | Consultar se o cliente está ativo | Recusar cadastro inativo |
| Oferta sem vagas | Consultar capacidade, ocupação e bloqueio | Recusar solicitação quando não há vaga |
| Redução de capacidade recusada | Comparar nova capacidade com ocupação | Manter capacidade anterior se a nova for inferior à ocupação |
| Pedido duplicado | Consultar registros não cancelados do mesmo cliente e oferta | Recusar nova solicitação duplicada |
| Confirmação ou conclusão indisponível | Consultar status atual | Permitir confirmação apenas de pendentes e conclusão apenas de confirmados |

Na etapa de interface, esses cenários deverão ser reproduzidos com dados fictícios e feedback compreensível para o usuário.
