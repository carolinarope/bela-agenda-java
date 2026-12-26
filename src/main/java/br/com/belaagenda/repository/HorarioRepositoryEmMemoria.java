package br.com.belaagenda.repository;

import br.com.belaagenda.model.Estabelecimento;
import br.com.belaagenda.model.HorarioDisponivel;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class HorarioRepositoryEmMemoria implements HorarioRepository {
    private record ChaveHorario(Estabelecimento estabelecimento, LocalDateTime inicio) {}

    private final Map<ChaveHorario, HorarioDisponivel> ofertas = new LinkedHashMap<>();

    @Override
    public HorarioDisponivel registrarSeAusente(HorarioDisponivel oferta) {
        ChaveHorario chave = new ChaveHorario(oferta.getEstabelecimento(), oferta.getInicio());
        return ofertas.computeIfAbsent(chave, k -> oferta);
    }

    @Override
    public Optional<HorarioDisponivel> buscar(Estabelecimento estabelecimento, LocalDateTime inicio) {
        return Optional.ofNullable(ofertas.get(new ChaveHorario(estabelecimento, inicio)));
    }

    @Override
    public List<HorarioDisponivel> listar() {
        return List.copyOf(ofertas.values());
    }
}
