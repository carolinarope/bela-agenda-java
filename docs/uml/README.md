# Bela Agenda • Modelagem e decisões da etapa 2

Se duas clientes chamadas Ana reservarem as duas vagas das 9h, uma terceira pessoa não poderá agendar. O cancelamento reduz a ocupação. Se a oferta estiver bloqueada, a agenda continua mostrando zero vagas disponíveis.

## Por que separar as ofertas?

O serviço coordenava solicitações e mantinha o mapa de horários. Para que as telas consultem uma agenda comum, o serviço recebe um `HorarioRepository` pelo construtor. O repositório em memória mantém uma oferta por estabelecimento e início. A oferta calcula a ocupação e valida a capacidade. Essa divisão aplica responsabilidade única e inversão de dependência.

O cadastro de serviço deixou de exigir duração (#11). Cabe ao estabelecimento organizar intervalos entre inícios diferentes. A aplicação ainda usa identidade de objetos e não persiste dados. Com JDBC será preciso definir IDs, gravação de alterações e controle transacional das vagas.

## Rastreabilidade

O [diagrama de classes](01_Classes.png) representa o código. Os demais diagramas descrevem os fluxos previstos nos [requisitos](../Requisitos.md), inclusive interações planejadas para o Swing.

| Requisitos | Casos de uso | Atividades |
|---|---|---|
| RF01 e RF02 | [Clientes e serviços](02_Cadastros.png) | [Cadastrar cliente](05_Cadastrar_cliente.png) |
| RF03 | [Estabelecimento e horários](04_Ofertas.png) | A disponibilidade é verificada na solicitação |
| RF04 e RF05 | [Agenda](03_Agenda.png) | [Solicitar](06_Solicitar_agendamento.png) e [cancelar](07_Cancelar_agendamento.png) |

Os arquivos PlantUML ficam ao lado dos PNG. Os testes de regressão estão em [AgendamentoServiceTest](../../src/test/java/br/com/belaagenda/service/AgendamentoServiceTest.java) e [ArquiteturaTest](../../src/test/java/br/com/belaagenda/service/ArquiteturaTest.java).
