package ithub.ui;

import java.util.List;
import java.util.Objects;

import ithub.domain.Equipamento;
import ithub.service.EquipamentoService;

/** Camada de entrada para as operações do catálogo de equipamentos. */
public class EquipamentoController {
    private final EquipamentoService equipamentoService;

    public EquipamentoController() {
        this(new EquipamentoService());
    }

    public EquipamentoController(EquipamentoService equipamentoService) {
        this.equipamentoService = Objects.requireNonNull(equipamentoService,
                "O serviço de equipamentos é obrigatório.");
    }

    public Equipamento cadastrarEquipamento(String id, String nome, String categoria, double valorDiaria) {
        return equipamentoService.cadastrarEquipamento(id, nome, categoria, valorDiaria);
    }

    public Equipamento aprovarAuditoria(String id) {
        equipamentoService.aprovarAuditoriaELiberar(id);
        return consultarPorId(id);
    }

    public Equipamento consultarPorId(String id) {
        return equipamentoService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Equipamento não encontrado: " + id));
    }

    public List<Equipamento> listarDisponiveis() {
        return equipamentoService.listarDisponiveis();
    }

    public List<Equipamento> listarDisponiveisPorCategoria(String categoria) {
        return equipamentoService.listarDisponiveisPorCategoria(categoria);
    }

    public Equipamento marcarIndisponivel(String id) {
        equipamentoService.marcarIndisponivel(id);
        return consultarPorId(id);
    }

    public Equipamento marcarDisponivel(String id) {
        equipamentoService.marcarDisponivel(id);
        return consultarPorId(id);
    }
}
