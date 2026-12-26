package br.com.belaagenda;

import br.com.belaagenda.repository.HorarioRepositoryEmMemoria;
import br.com.belaagenda.model.Agendamento;
import br.com.belaagenda.model.Cliente;
import br.com.belaagenda.model.Estabelecimento;
import br.com.belaagenda.model.HorarioDisponivel;
import br.com.belaagenda.model.Servico;
import br.com.belaagenda.service.AgendamentoService;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Executa uma demonstração das regras de agendamento em memória.
 */
public class BelaAgenda {

    /**
     * Inicializa a classe de demonstração.
     */
    public BelaAgenda() {
    }

    /**
     * Demonstra a ocupação de duas vagas e a recusa de uma terceira solicitação.
     *
     * @param args argumentos de linha de comando (não utilizados)
     */
    public static void main(String[] args) {
        Estabelecimento salao = new Estabelecimento("Studio Bela", "3433330000");
        Servico manicure = new Servico("Manicure", new BigDecimal("45.00"), salao);

        HorarioDisponivel horario = new HorarioDisponivel(
                LocalDate.now().plusDays(1).atTime(9, 0), 2, salao
        );

        Cliente ana1 = new Cliente("Ana Maria", "34999990000", "ana1@example.com");
        Cliente ana2 = new Cliente("Ana Maria", "34999990001", "ana2@example.com");
        Cliente bia = new Cliente("Bia", "34999990002", "bia@example.com");

        AgendamentoService agenda = new AgendamentoService(new HorarioRepositoryEmMemoria());
        agenda.registrarHorario(horario);
        System.out.println("Vagas iniciais: " + agenda.consultarVagas(horario));

        Agendamento primeiro = agenda.solicitar(ana1, manicure, horario);
        agenda.solicitar(ana2, manicure, horario);

        System.out.println("Primeiro pedido: " + primeiro.getStatus());
        System.out.println("Vagas restantes: " + agenda.consultarVagas(horario));

        try {
            agenda.solicitar(bia, manicure, horario);
            System.out.println("Falha no teste: terceiro pedido aceito.");
        } catch (IllegalStateException erro) {
            System.out.println("Terceiro pedido: " + erro.getMessage());
        }

        System.out.println("Pedidos registrados: " + agenda.listarAgendamentos().size());
    }
}
