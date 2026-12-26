package br.com.belaagenda.service;

import br.com.belaagenda.model.Estabelecimento;
import br.com.belaagenda.model.HorarioDisponivel;
import br.com.belaagenda.model.Servico;
import br.com.belaagenda.repository.HorarioRepository;
import br.com.belaagenda.repository.HorarioRepositoryEmMemoria;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ArquiteturaTest {
    private final HorarioRepository ofertas = new HorarioRepositoryEmMemoria();
    private final Estabelecimento salao = new Estabelecimento("Studio Bela", "3433330000");
    private final LocalDateTime inicio = LocalDateTime.of(2027, 1, 4, 9, 0);
    private final HorarioDisponivel horario = new HorarioDisponivel(inicio, 2, salao);

    @Test
    void doisServicosPodemConsultarOMesmoRepositorio() {
        new AgendamentoService(ofertas).registrarHorario(horario);
        assertEquals(2, new AgendamentoService(ofertas).consultarVagas(horario));
    }

    @Test
    void mesmaChavePreservaOfertaOriginal() {
        ofertas.registrarSeAusente(horario);
        assertSame(horario, ofertas.registrarSeAusente(new HorarioDisponivel(inicio, 5, salao)));
        assertEquals(1, ofertas.listar().size());
    }

    @Test
    void estabelecimentosDistintosPodemOferecerOMesmoInicio() {
        Estabelecimento outro = new Estabelecimento("Bela Centro", "3433330001");
        HorarioDisponivel segunda = new HorarioDisponivel(inicio, 1, outro);
        ofertas.registrarSeAusente(horario);
        ofertas.registrarSeAusente(segunda);
        assertSame(segunda, ofertas.buscar(outro, inicio).orElseThrow());
        assertEquals(List.of(horario, segunda), ofertas.listar());
    }

    @Test
    void listaExternaNaoPodeExcluirOfertas() {
        ofertas.registrarSeAusente(horario);
        assertThrows(UnsupportedOperationException.class, () -> ofertas.listar().clear());
    }

    @Test
    void atualizaServicoSemExigirDuracao() {
        Servico servico = new Servico("Manicure", BigDecimal.TEN, salao);
        servico.atualizarDados("Unhas", new BigDecimal("35.00"));
        assertEquals("Unhas", servico.getNome());
        assertEquals(new BigDecimal("35.00"), servico.getPreco());
        assertSame(salao, servico.getEstabelecimento());
    }

    @Test
    void precoInvalidoPreservaDadosAnteriores() {
        Servico servico = new Servico("Manicure", BigDecimal.TEN, salao);
        assertThrows(IllegalArgumentException.class,
                () -> servico.atualizarDados("Outro", new BigDecimal("-1")));
        assertEquals("Manicure", servico.getNome());
        assertEquals(BigDecimal.TEN, servico.getPreco());
    }
}
