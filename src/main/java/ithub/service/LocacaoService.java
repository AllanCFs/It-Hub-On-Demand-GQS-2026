package ithub.service;

import ithub.domain.ReservaLocacao;
import ithub.domain.Usuario;
import ithub.infra.PagamentoSplitAdapter;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class LocacaoService {

    private static final double DISTANCIA_MAXIMA_ATENDIMENTO_KM = 50.0;
    private static final double REPUTACAO_MINIMA_LOCATARIO = 3.0;

    private final PrecificacaoService precificacaoService;
    private final PagamentoSplitAdapter pagamentoSplitAdapter;
    private final Map<String, ReservaLocacao> reservas = new HashMap<>();
    private final Set<String> equipamentosAlugadosNoMomento = new HashSet<>();

    public LocacaoService(PrecificacaoService precificacaoService, PagamentoSplitAdapter pagamentoSplitAdapter) {
        this.precificacaoService = precificacaoService;
        this.pagamentoSplitAdapter = pagamentoSplitAdapter;
    }

    public ReservaLocacao realizarLocacao(Usuario locatario, Usuario locador, String codigoEquipamento,
                                          double valorDiaria, int dias, double distanciaKm, boolean urgente) {
        validarParticipantes(locatario, locador);

        if (equipamentosAlugadosNoMomento.contains(codigoEquipamento)) {
            throw new IllegalStateException("Equipamento indisponível (já está alugado).");
        }
        if (distanciaKm > DISTANCIA_MAXIMA_ATENDIMENTO_KM) {
            throw new IllegalArgumentException("Fora da área de cobertura On-Demand (máximo 50 km).");
        }

        double valorTotal = precificacaoService.calcularValorTotalLocacao(valorDiaria, dias, distanciaKm, urgente);
        PagamentoSplitAdapter.ResultadoSplit split = pagamentoSplitAdapter.processarPagamentoComSplit(valorTotal);

        String idReserva = "RES-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        ReservaLocacao reserva = new ReservaLocacao(
                idReserva, locatario, locador, codigoEquipamento, dias,
                split.getValorTotal(), split.getRepasseLocador(), split.getTaxaPlataforma()
        );

        reservas.put(idReserva, reserva);
        equipamentosAlugadosNoMomento.add(codigoEquipamento);
        return reserva;
    }

    public void cancelarReserva(String idReserva) {
        ReservaLocacao reserva = buscarReservaObrigatoria(idReserva);
        reserva.cancelar();
        equipamentosAlugadosNoMomento.remove(reserva.getCodigoEquipamento());
    }

    public void finalizarReserva(String idReserva) {
        ReservaLocacao reserva = buscarReservaObrigatoria(idReserva);
        reserva.finalizar();
        equipamentosAlugadosNoMomento.remove(reserva.getCodigoEquipamento());
    }

    public boolean isEquipamentoDisponivel(String codigoEquipamento) {
        return !equipamentosAlugadosNoMomento.contains(codigoEquipamento);
    }

    private void validarParticipantes(Usuario locatario, Usuario locador) {
        if (locatario == null || locador == null) {
            throw new IllegalArgumentException("Locatário e locador são obrigatórios.");
        }
        if (!locatario.isAtivo() || !locador.isAtivo()) {
            throw new IllegalStateException("Ambos os usuários devem estar ativos na plataforma.");
        }
        if (locatario.getId().equals(locador.getId())) {
            throw new IllegalArgumentException("O locador não pode alugar o próprio equipamento.");
        }
        if (locatario.getReputacao() < REPUTACAO_MINIMA_LOCATARIO) {
            throw new IllegalStateException("Locatário com reputação abaixo do mínimo permitido (3.0).");
        }
    }

    private ReservaLocacao buscarReservaObrigatoria(String idReserva) {
        ReservaLocacao reserva = reservas.get(idReserva);
        if (reserva == null) {
            throw new IllegalArgumentException("Reserva não encontrada: " + idReserva);
        }
        return reserva;
    }
}