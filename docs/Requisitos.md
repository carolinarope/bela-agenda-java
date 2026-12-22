# Bela Agenda — Requisitos e regras de negócio

## Objetivo

Organizar os atendimentos de estabelecimentos de beleza. O usuário da aplicação
é a pessoa responsável pela gestão dos clientes, serviços e agendamentos.

## Requisitos funcionais

| ID | Requisito | Critério de aceite |
|---|---|---|
| RF01 | Manter dados de clientes | Validar nome, telefone com DDD e e-mail; permitir homônimos; preservar dados anteriores se a edição falhar. |
| RF02 | Manter estabelecimento e serviços | Vincular cada serviço a um estabelecimento; exigir nome, preço não negativo e duração positiva. |
| RF03 | Ofertar horários | Exigir início e capacidade positiva; horários bloqueados oferecem zero vagas. |
| RF04 | Solicitar agendamento | Criar pedido pendente somente para cliente ativo, estabelecimento compatível e vaga disponível. |
| RF05 | Gerenciar estados e histórico | Confirmar pedidos pendentes, concluir confirmados, cancelar pendentes ou confirmados e liberar a vaga sem excluir o registro. |

## Requisitos não funcionais e evolução

- Separação entre domínio, regras de negócio e apresentação.
- Aplicação desktop Java, com persistência MySQL planejada.
- Interface com navegação clara, acessibilidade e feedback de operações.
- Utilização de dados fictícios nas demonstrações.

## Limitações conhecidas do protótipo

- Os dados são mantidos somente em memória.
- A identificação persistente será implementada com o armazenamento definitivo.
- As ofertas são cadastradas de forma centralizada e identificadas pelo estabelecimento e pela data e hora de início. A consulta e o agendamento utilizam a oferta registrada.
- A redução de capacidade abaixo da ocupação permanece pendente de correção ([Issue #4](https://github.com/carolinarope/bela-agenda-java/issues/4)).
- O núcleo atual possui 15 cenários de testes unitários automatizados com JUnit.
- O projeto de UX/UI foi concluído, mas as interfaces gráficas ainda não foram implementadas.
- O protótipo de interfaces não prevê duração fixa do serviço; o domínio Java ainda exige duração positiva (RF02). A adequação será feita em alteração técnica posterior.
- A aplicação ainda não calcula automaticamente conflitos entre ofertas com horários iniciais distintos.
- A persistência com MySQL será desenvolvida posteriormente.
