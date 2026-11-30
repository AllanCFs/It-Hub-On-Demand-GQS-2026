package ithub.bdd;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.Before;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Então;
import io.cucumber.java.pt.Quando;
import ithub.domain.Equipamento;
import ithub.ui.EquipamentoController;

public class EquipamentoSteps {
    private EquipamentoController controller;
    private List<Equipamento> resultado;

    @Before
    public void iniciarCenario() {
        controller = new EquipamentoController();
    }

    @Dado("um catálogo vazio")
    public void catalogoVazio() {
        // Cada cenário recebe um controller novo.
    }

    @Quando("cadastro {string} na categoria {string}")
    public void cadastrarEquipamento(String id, String categoria) {
        controller.cadastrarEquipamento(id, "Equipamento " + id, categoria, 50.0);
    }

    @Então("o equipamento {string} fica com status {string}")
    public void verificarStatus(String id, String statusEsperado) {
        assertEquals(statusEsperado, controller.consultarPorId(id).getStatus());
    }

    @Dado("o equipamento {string} está pendente de auditoria")
    public void equipamentoPendente(String id) {
        controller.cadastrarEquipamento(id, "Equipamento " + id, "Geral", 50.0);
    }

    @Quando("aprovo a auditoria de {string}")
    public void aprovarAuditoria(String id) {
        controller.aprovarAuditoria(id);
    }

    @Dado("um item pendente {string} e um item disponível {string}")
    public void cadastrarPendenteEDisponivel(String idPendente, String idDisponivel) {
        controller.cadastrarEquipamento(idPendente, "Pendente", "Geral", 30.0);
        controller.cadastrarEquipamento(idDisponivel, "Disponível", "Geral", 30.0);
        controller.aprovarAuditoria(idDisponivel);
    }

    @Quando("consulto os equipamentos disponíveis")
    public void consultarDisponiveis() {
        resultado = controller.listarDisponiveis();
    }

    @Então("a lista contém {string} e não contém {string}")
    public void verificarConteudoDaLista(String incluido, String excluido) {
        assertTrue(resultado.stream().anyMatch(equipamento -> equipamento.getId().equals(incluido)));
        assertFalse(resultado.stream().anyMatch(equipamento -> equipamento.getId().equals(excluido)));
    }

    @Dado("itens disponíveis nas categorias {string} e {string}")
    public void cadastrarCategoriasDisponiveis(String categoria1, String categoria2) {
        controller.cadastrarEquipamento("EQ-FERRAMENTA", "Furadeira", categoria1, 45.0);
        controller.cadastrarEquipamento("EQ-FOTO", "Câmera", categoria2, 80.0);
        controller.aprovarAuditoria("EQ-FERRAMENTA");
        controller.aprovarAuditoria("EQ-FOTO");
    }

    @Quando("filtro a categoria {string}")
    public void filtrarCategoria(String categoria) {
        resultado = controller.listarDisponiveisPorCategoria(categoria);
    }

    @Então("o resultado contém apenas o equipamento {string}")
    public void verificarResultadoDaBusca(String idEsperado) {
        assertEquals(List.of(idEsperado), resultado.stream().map(Equipamento::getId).toList());
    }

    @Dado("o equipamento {string} está aprovado")
    public void equipamentoAprovado(String id) {
        controller.cadastrarEquipamento(id, "Equipamento " + id, "Geral", 50.0);
        controller.aprovarAuditoria(id);
    }

    @Quando("marco {string} como indisponível")
    public void indisponibilizar(String id) {
        controller.marcarIndisponivel(id);
    }

    @Então("o equipamento {string} fica indisponível e some da lista")
    public void verificarIndisponibilidade(String id) {
        assertEquals("INDISPONIVEL", controller.consultarPorId(id).getStatus());
        assertFalse(controller.listarDisponiveis().stream()
                .anyMatch(equipamento -> equipamento.getId().equals(id)));
    }
}
