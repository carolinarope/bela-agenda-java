package br.com.belaagenda.service;

import br.com.belaagenda.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class AgendamentoServiceTest {

    private AgendamentoService agenda;
    private Estabelecimento salao;
    private HorarioDisponivel horario;
    private Servico servico;
    private Cliente cliente;

    @BeforeEach
    void prepararTeste() {

        agenda = new AgendamentoService();

        salao = new Estabelecimento(
                "Studio Bela",
                "3433330000"
        );

        horario = new HorarioDisponivel(
                LocalDateTime.now().plusDays(1),
                2,
                salao
        );

        agenda.registrarHorario(horario);

        servico = new Servico(
                "Manicure",
                new BigDecimal("45.00"),
                60,
                salao
        );

        cliente = new Cliente(
                "Ana Maria",
                "34999990000",
                "ana@example.com"
        );
    }
    @Test
    void deveRetornarDuasVagasQuandoHorarioEstaVazio() {

        int vagas = agenda.consultarVagas(horario);

        assertEquals(2, vagas);
    }

    @Test
    void deveOcuparUmaVagaAoSolicitarAgendamento() {

        agenda.solicitar(cliente, servico, horario);

        assertEquals(1, agenda.consultarVagas(horario));
    }
    @Test
    void deveCriarAgendamentoComStatusPendente() {

        Agendamento agendamento =
                agenda.solicitar(cliente, servico, horario);

        assertEquals(
                StatusAgendamento.PENDENTE,
                agendamento.getStatus()
        );
    }
    @Test
    void deveLiberarVagaAoCancelarAgendamento() {

        Agendamento agendamento =
                agenda.solicitar(cliente, servico, horario);

        agendamento.cancelar();

        assertEquals(2, agenda.consultarVagas(horario));
    }
    @Test
    void deveImpedirAgendamentoEmHorarioBloqueado() {

        horario.bloquear();

        assertThrows(
                IllegalStateException.class,
                () -> agenda.solicitar(cliente, servico, horario)
        );
    }

    @Test
    void deveRecusarAgendamentoQuandoNaoHaVagas() {

        Cliente cliente2 = new Cliente(
                "Beatriz", "34999990001", "bia@example.com"
        );

        Cliente cliente3 = new Cliente(
                "Mariana", "34999990002", "mari@example.com"
        );

        agenda.solicitar(cliente, servico, horario);
        agenda.solicitar(cliente2, servico, horario);

        assertThrows(
                IllegalStateException.class,
                () -> agenda.solicitar(cliente3, servico, horario)
        );

        assertEquals(0, agenda.consultarVagas(horario));
    }

    @Test
    void deveImpedirAgendamentoDeClienteInativo() {

        cliente.inativar();

        assertThrows(
                IllegalStateException.class,
                () -> agenda.solicitar(cliente, servico, horario)
        );
    }
    @Test
    void deveImpedirAgendamentoDuplicadoParaMesmoCliente() {

        agenda.solicitar(cliente, servico, horario);

        assertThrows(
                IllegalStateException.class,
                () -> agenda.solicitar(cliente, servico, horario)
        );

        assertEquals(1, agenda.consultarVagas(horario));
        assertEquals(1, agenda.listarAgendamentos().size());
    }

    @Test
    void devePermitirAgendamentosDeClientesHomonimos() {

        Cliente homonima = new Cliente(
                cliente.getNome(),
                "34999990001",
                "outra.ana@example.com"
        );

        agenda.solicitar(cliente, servico, horario);
        agenda.solicitar(homonima, servico, horario);

        assertEquals(0, agenda.consultarVagas(horario));
        assertEquals(2, agenda.listarAgendamentos().size());
    }

    @Test
    void devePermitirNovoAgendamentoAposCancelamento() {

        Agendamento primeiro =
                agenda.solicitar(cliente, servico, horario);

        primeiro.cancelar();

        Agendamento novo =
                agenda.solicitar(cliente, servico, horario);

        assertEquals(StatusAgendamento.PENDENTE, novo.getStatus());
        assertEquals(1, agenda.consultarVagas(horario));
        assertEquals(2, agenda.listarAgendamentos().size());
    }

    @Test
    void deveContabilizarVagasDaMesmaOferta() {

        HorarioDisponivel copia = new HorarioDisponivel(
                horario.getInicio(),
                2,
                salao
        );

        agenda.solicitar(cliente, servico, horario);

        assertEquals(1, agenda.consultarVagas(copia));
    }

    @Test
    void deveImpedirCadastroDeOfertaDuplicada() {

        HorarioDisponivel copia = new HorarioDisponivel(
                horario.getInicio(),
                5,
                salao
        );

        assertThrows(
                IllegalStateException.class,
                () -> agenda.registrarHorario(copia)
        );

        assertEquals(2, agenda.consultarVagas(horario));
    }

    @Test
    void deveRespeitarCapacidadeDaOfertaRegistrada() {

        HorarioDisponivel copia = new HorarioDisponivel(
                horario.getInicio(),
                99,
                salao
        );

        Cliente cliente2 = new Cliente(
                "Beatriz", "34999990001", "bia@example.com"
        );

        Cliente cliente3 = new Cliente(
                "Mariana", "34999990002", "mari@example.com"
        );

        agenda.solicitar(cliente, servico, horario);
        agenda.solicitar(cliente2, servico, copia);

        assertThrows(
                IllegalStateException.class,
                () -> agenda.solicitar(cliente3, servico, copia)
        );

        assertEquals(0, agenda.consultarVagas(horario));
        assertEquals(0, agenda.consultarVagas(copia));
    }

    @Test
    void deveRespeitarBloqueioDaOfertaRegistrada() {

        HorarioDisponivel copia = new HorarioDisponivel(
                horario.getInicio(),
                2,
                salao
        );

        horario.bloquear();

        assertEquals(0, agenda.consultarVagas(copia));

        assertThrows(
                IllegalStateException.class,
                () -> agenda.solicitar(cliente, servico, copia)
        );
    }

    @Test
    void deveImpedirDuplicidadeMesmoComCopiaDoHorario() {

        HorarioDisponivel copia = new HorarioDisponivel(
                horario.getInicio(),
                2,
                salao
        );

        agenda.solicitar(cliente, servico, horario);

        assertThrows(
                IllegalStateException.class,
                () -> agenda.solicitar(cliente, servico, copia)
        );

        assertEquals(1, agenda.consultarVagas(horario));
        assertEquals(1, agenda.listarAgendamentos().size());
    }

}