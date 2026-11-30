# Plano de Testes — IT-Hub On-Demand

## Objetivo e escopo

Validar as operações do catálogo de equipamentos, suas regras de cadastro e transições de estado. O plano cobre testes unitários JUnit 5 e cinco cenários BDD com Cucumber/Gherkin em português. Serviços externos, persistência e interface gráfica/web não fazem parte deste escopo.

## Ambiente

- Sistema operacional: Windows 11
- JDK: Java 21 LTS
- Maven: 3.10.1
- Comando de execução: `mvn clean test`

## Critérios de entrada

- JDK 21 selecionado no ambiente (`JAVA_HOME`).
- Dependências Maven disponíveis.
- Fontes e recursos de teste presentes no projeto.

## Critérios de saída

- Compilação das fontes de produção e teste concluída.
- Nove testes unitários e cinco cenários BDD executados.
- Zero falhas, erros ou testes ignorados.

## Casos BDD

| ID | Cenário | Preparação | Ação | Resultado esperado |
|----|---------|------------|------|--------------------|
| BDD-01 | Cadastrar equipamento aguardando auditoria | Catálogo vazio | Cadastrar EQ-001 | Status `PENDENTE_AUDITORIA` |
| BDD-02 | Aprovar equipamento após auditoria | EQ-002 pendente | Aprovar auditoria | Status `DISPONIVEL` |
| BDD-03 | Listar somente aprovados | Um item pendente e um disponível | Consultar disponíveis | Lista inclui o disponível e exclui o pendente |
| BDD-04 | Filtrar disponíveis por categoria | Equipamentos em Ferramentas e Fotografia | Filtrar Ferramentas | Resultado inclui somente EQ-FERRAMENTA |
| BDD-05 | Retirar item da lista de disponíveis | EQ-INDISP aprovado | Marcar como indisponível | Status `INDISPONIVEL` e item ausente da lista |

## Cobertura unitária

`EquipamentoControllerTest` valida cadastro, estado inicial, aprovação, consulta por ID, consulta inexistente, listagem de disponíveis, filtro por categoria sem distinção entre maiúsculas/minúsculas, retirada e reativação, rejeição de ID duplicado e entradas inválidas, além de impedir aprovação repetida.

## Evidência e observações

O registro da execução concluída está em [evidencias/execucao-2026-11-30.md](evidencias/execucao-2026-11-30.md). Os relatórios Surefire são gerados em `target/surefire-reports/` ao executar Maven.

O repositório de equipamentos é em memória. Os testes não realizam chamadas de rede, operações de banco de dados ou transações reais de pagamento.
