package ithub.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ithub.domain.Equipamento;

public class EquipamentoService {
    private final List<Equipamento> repositorio = new ArrayList<>();

    public Equipamento cadastrarEquipamento(String id, String nome, String categoria, double valorDiaria) {
        validarTexto(id, "O identificador do equipamento é obrigatório.");
        validarTexto(categoria, "A categoria do equipamento é obrigatória.");
        if (!Double.isFinite(valorDiaria)) {
            throw new IllegalArgumentException("O valor da diária deve ser finito.");
        }
        if (buscarPorId(id).isPresent()) {
            throw new IllegalArgumentException("Já existe um equipamento com o identificador informado.");
        }
        Equipamento equipamento = new Equipamento(id, nome, categoria, valorDiaria);
        repositorio.add(equipamento);
        return equipamento;
    }

    public void aprovarAuditoriaELiberar(String id) {
        Equipamento eq = buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Equipamento não encontrado."));
        if (!"PENDENTE_AUDITORIA".equals(eq.getStatus())) {
            throw new IllegalStateException("Apenas equipamentos pendentes podem ser aprovados.");
        }
        eq.setStatus("DISPONIVEL");
    }

    public Optional<Equipamento> buscarPorId(String id) {
        validarTexto(id, "O identificador do equipamento é obrigatório.");
        return repositorio.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst();
    }

    public List<Equipamento> listarDisponiveis() {
        return repositorio.stream()
                .filter(e -> "DISPONIVEL".equals(e.getStatus()))
                .toList();
    }

    public List<Equipamento> listarDisponiveisPorCategoria(String categoria) {
        validarTexto(categoria, "A categoria do equipamento é obrigatória.");
        return repositorio.stream()
                .filter(e -> "DISPONIVEL".equals(e.getStatus()))
                .filter(e -> e.getCategoria().equalsIgnoreCase(categoria.trim()))
                .toList();
    }

    public void marcarIndisponivel(String id) {
        Equipamento equipamento = buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Equipamento não encontrado."));
        if (!"DISPONIVEL".equals(equipamento.getStatus())) {
            throw new IllegalStateException("Apenas equipamentos disponíveis podem ser indisponibilizados.");
        }
        equipamento.setStatus("INDISPONIVEL");
    }

    public void marcarDisponivel(String id) {
        Equipamento equipamento = buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Equipamento não encontrado."));
        if (!"INDISPONIVEL".equals(equipamento.getStatus())) {
            throw new IllegalStateException("Apenas equipamentos indisponíveis podem ser reativados.");
        }
        equipamento.setStatus("DISPONIVEL");
    }

    private void validarTexto(String valor, String mensagem) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(mensagem);
        }
    }
}