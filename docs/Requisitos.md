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
- O cálculo de ocupação usa a mesma instância de oferta de horário.
- A redução de capacidade abaixo da ocupação necessita de revisão.
- Testes automatizados, interface e persistência serão desenvolvidos incrementalmente.
