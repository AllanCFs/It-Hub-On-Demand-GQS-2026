package ithub.ui;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import ithub.domain.Equipamento;

class EquipamentoControllerTest {
    private final EquipamentoController controller = new EquipamentoController();

    @Test
    void cadastraEquipamentoComoPendenteDeAuditoria() {
        Equipamento equipamento = controller.cadastrarEquipamento("EQ-01", "Furadeira", "Ferramentas", 45.0);

        assertEquals("EQ-01", equipamento.getId());
        assertEquals("PENDENTE_AUDITORIA", equipamento.getStatus());
    }

    @Test
    void aprovaAuditoriaEDisponibilizaEquipamento() {
        controller.cadastrarEquipamento("EQ-02", "Serra", "Ferramentas", 60.0);

        Equipamento aprovado = controller.aprovarAuditoria("EQ-02");

        assertEquals("DISPONIVEL", aprovado.getStatus());
    }

    @Test
    void consultaEquipamentoPorIdentificador() {
        controller.cadastrarEquipamento("EQ-03", "Escada", "Acesso", 25.0);

        assertEquals("Escada", controller.consultarPorId("EQ-03").getNome());
    }

    @Test
    void rejeitaConsultaDeEquipamentoInexistente() {
        IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class,
                () -> controller.consultarPorId("EQ-X"));
        assertEquals("Equipamento não encontrado: EQ-X", excecao.getMessage());
    }

    @Test
    void listaSomenteEquipamentosDisponiveis() {
        controller.cadastrarEquipamento("EQ-04", "Pendente", "A", 20.0);
        controller.cadastrarEquipamento("EQ-05", "Aprovado", "B", 20.0);
        controller.aprovarAuditoria("EQ-05");

        List<Equipamento> disponiveis = controller.listarDisponiveis();

        assertEquals(1, disponiveis.size());
        assertEquals("EQ-05", disponiveis.getFirst().getId());
    }

    @Test
    void filtraDisponiveisPorCategoriaSemDiferenciarMaiusculas() {
        controller.cadastrarEquipamento("EQ-06", "Furadeira", "Ferramentas", 40.0);
        controller.cadastrarEquipamento("EQ-07", "Câmera", "Foto", 80.0);
        controller.aprovarAuditoria("EQ-06");
        controller.aprovarAuditoria("EQ-07");

        List<Equipamento> encontrados = controller.listarDisponiveisPorCategoria(" ferramentas ");

        assertEquals(1, encontrados.size());
        assertEquals("EQ-06", encontrados.getFirst().getId());
    }

    @Test
    void indisponibilizaEPermiteReativarEquipamentoAprovado() {
        controller.cadastrarEquipamento("EQ-08", "Projetor", "Vídeo", 70.0);
        controller.aprovarAuditoria("EQ-08");

        assertEquals("INDISPONIVEL", controller.marcarIndisponivel("EQ-08").getStatus());
        assertFalse(controller.listarDisponiveis().stream().anyMatch(eq -> eq.getId().equals("EQ-08")));
        assertEquals("DISPONIVEL", controller.marcarDisponivel("EQ-08").getStatus());
        assertTrue(controller.listarDisponiveis().stream().anyMatch(eq -> eq.getId().equals("EQ-08")));
    }

    @Test
    void rejeitaIdentificadorDuplicadoECadastroInvalido() {
        controller.cadastrarEquipamento("EQ-09", "Bomba", "Água", 35.0);

        assertEquals("Já existe um equipamento com o identificador informado.",
                assertThrows(IllegalArgumentException.class,
                        () -> controller.cadastrarEquipamento("EQ-09", "Outra bomba", "Água", 40.0))
                        .getMessage());
        assertEquals("O identificador do equipamento é obrigatório.",
                assertThrows(IllegalArgumentException.class,
                        () -> controller.cadastrarEquipamento(" ", "Bomba", "Água", 35.0))
                        .getMessage());
        assertEquals("O valor da diária deve ser finito.",
                assertThrows(IllegalArgumentException.class,
                        () -> controller.cadastrarEquipamento("EQ-10", "Bomba", "Água", Double.NaN))
                        .getMessage());
    }

    @Test
    void naoAprovaEquipamentoDuasVezes() {
        controller.cadastrarEquipamento("EQ-11", "Compressor", "Ar", 90.0);
        controller.aprovarAuditoria("EQ-11");

        assertEquals("Apenas equipamentos pendentes podem ser aprovados.",
                assertThrows(IllegalStateException.class, () -> controller.aprovarAuditoria("EQ-11"))
                        .getMessage());
    }
}
