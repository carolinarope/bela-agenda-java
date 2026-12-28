# Bela Agenda — Requisitos e regras de negócio

## 1. Objetivo

Auxiliar estabelecimentos de beleza e bem-estar na organização de clientes, serviços, horários e atendimentos, permitindo acompanhar a disponibilidade e a situação dos agendamentos.

## 2. Usuários previstos

| Usuário | Responsabilidades |
|---|---|
| Atendente | Consultar a agenda, gerenciar clientes e acompanhar agendamentos |
| Responsável pelo estabelecimento | Gerenciar serviços, dados do estabelecimento e disponibilidade |

A mesma pessoa pode exercer os dois papéis. O controle de acesso por perfil está fora do escopo atual.

## 3. Requisitos funcionais

Os requisitos descrevem o comportamento esperado do sistema. A seção 7 identifica os limites da versão atual.

### RF01 — Gerenciar clientes

O sistema deve permitir o cadastro, a consulta, a atualização, a inativação e a reativação de clientes.

**Critérios de aceite**

- Exigir nome, telefone com DDD e e-mail válidos.
- Permitir clientes com nomes iguais.
- Preservar os dados anteriores quando uma atualização for inválida.
- Impedir novas solicitações de clientes inativos.

### RF02 — Gerenciar estabelecimento e serviços

O sistema deve permitir o registro e a atualização das informações do estabelecimento e dos serviços oferecidos.

**Critérios de aceite**

- Exigir nome e telefone válidos para o estabelecimento.
- Vincular cada serviço a um estabelecimento.
- Exigir nome válido e preço não negativo para cada serviço.
- Exigir duração positiva para o serviço na versão atual.

### RF03 — Gerenciar horários e disponibilidade

O estabelecimento deve poder definir os horários disponíveis e a capacidade de atendimento de cada oferta.

**Critérios de aceite**

- Exigir data, horário de início e capacidade positiva.
- Impedir ofertas duplicadas para o mesmo estabelecimento, data e hora de início.
- Permitir o bloqueio e o desbloqueio de horários sem remover os agendamentos existentes.
- Impedir a redução da capacidade abaixo da ocupação.
- Preservar a capacidade anterior quando a alteração for inválida.

### RF04 — Solicitar agendamento

O sistema deve permitir a solicitação de um atendimento mediante a seleção de cliente, serviço e horário.

**Critérios de aceite**

- Exigir cliente ativo.
- Verificar se o horário está cadastrado e utilizar a oferta registrada.
- Verificar se o serviço pertence ao estabelecimento da oferta.
- Impedir solicitações em horários bloqueados ou sem vagas.
- Recusar a solicitação se o cliente já tiver um agendamento não cancelado na mesma oferta.
- Criar o agendamento com situação pendente.

### RF05 — Gerenciar atendimentos e histórico

O sistema deve permitir o acompanhamento da situação dos agendamentos, respeitando as transições permitidas.

**Critérios de aceite**

- Confirmar agendamentos pendentes.
- Concluir agendamentos confirmados.
- Cancelar agendamentos pendentes ou confirmados.
- Preservar os registros cancelados.
- Impedir alterações incompatíveis com a situação atual.

## 4. Regras de negócio

### Capacidade e disponibilidade

Uma oferta de horário corresponde a uma data e hora de início disponibilizadas por determinado estabelecimento.

| Conceito | Definição |
|---|---|
| Capacidade | Quantidade máxima de atendimentos permitidos |
| Ocupação | Quantidade de agendamentos não cancelados |
| Disponibilidade | Quantidade de vagas que podem receber novas solicitações |

Em uma oferta desbloqueada, **vagas disponíveis = capacidade − ocupação**.

Em uma oferta bloqueada, a disponibilidade é zero, independentemente da ocupação.

### Situação dos agendamentos

| Situação | Ocupa vaga | Próximas situações permitidas |
|---|---|---|
| Pendente | Sim | Confirmado ou cancelado |
| Confirmado | Sim | Concluído ou cancelado |
| Concluído | Sim | Nenhuma |
| Cancelado | Não | Nenhuma |

Um atendimento concluído permanece contabilizado na oferta original. O cancelamento reduz a ocupação e permite uma nova solicitação quando a oferta está desbloqueada e há vaga.

### Identificação de clientes

Clientes com nomes iguais devem ser tratados individualmente. O nome não deve ser utilizado como identificador único.

## 5. Requisitos não funcionais e restrições técnicas

| ID | Requisito |
|---|---|
| RNF01 | A aplicação deverá funcionar em ambiente desktop Java |
| RNF02 | A interface deverá apresentar mensagens compreensíveis para operações concluídas e dados inválidos |
| RNF03 | A interface deverá permitir navegação por teclado e identificação visual do foco |
| RNF04 | Os estados dos agendamentos deverão ser identificáveis sem depender exclusivamente de cores |
| RNF05 | A implementação deverá manter as regras de negócio separadas da apresentação |
| RNF06 | A versão final deverá preservar os dados entre execuções utilizando MySQL e JDBC |

## 6. Rastreabilidade

| Requisito | Classes relacionadas | Verificação |
|---|---|---|
| RF01 | `Cliente` | Clientes inativos e homônimos. Testes cadastrais específicos pendentes |
| RF02 | `Servico`, `Estabelecimento` | Testes específicos de validação cadastral pendentes |
| RF03 | `HorarioDisponivel`, `AgendamentoService` | Capacidade, ocupação, bloqueio e duplicidade de ofertas |
| RF04 | `AgendamentoService`, `HorarioDisponivel`, `Agendamento` | Solicitação, disponibilidade e duplicidade |
| RF05 | `Agendamento`, `StatusAgendamento`, `HorarioDisponivel` | Cancelamento, liberação de vagas e ocupação de atendimentos concluídos. Testes de transições inválidas pendentes |

As verificações do domínio estão em [AgendamentoServiceTest](../src/test/java/br/com/belaagenda/service/AgendamentoServiceTest.java). As interações com as telas deverão ser validadas durante a implementação da interface.

## 7. Escopo e limitações atuais

- Os dados são mantidos em memória durante a execução.
- A identificação de clientes e estabelecimentos depende das instâncias dos objetos.
- O histórico não preserva versões anteriores de preços ou informações cadastrais.
- A aplicação não verifica automaticamente conflitos entre ofertas com horários iniciais diferentes.
- A duração obrigatória dos serviços está em revisão para alinhamento com o protótipo de interfaces.
- As telas, os cadastros compartilhados e a persistência de dados estão planejados para as próximas versões.
