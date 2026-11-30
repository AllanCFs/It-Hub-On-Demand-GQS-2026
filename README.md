# It-Hub-On-Demand-GQS-2026

Projeto Java/Maven de marketplace B2B hiperlocal para cadastro e locação sob demanda de equipamentos.

## Requisitos e execução

- JDK 21 LTS
- Maven 3.9 ou superior (validado com Maven 3.10.1)

Configure `JAVA_HOME` para o JDK 21 e, na raiz do projeto, execute `mvn clean test`. Os relatórios Surefire são gerados em `target/surefire-reports/`.

## Funcionalidades implementadas

O `EquipamentoController` oferece cadastro de equipamentos com validação, aprovação de auditoria, consulta por ID, listagem de disponíveis, filtro por categoria, retirada de disponibilidade e reativação de equipamentos.

O domínio também contém regras de precificação, cálculo de distância e busca por raio, ciclo de reservas com validação de participantes e cálculo de split de pagamento.

## Organização

- `ithub.domain`: entidades e estados de negócio.
- `ithub.service`: serviços de equipamentos, locação, precificação e geolocalização.
- `ithub.infra`: adaptador de divisão de pagamentos.
- `ithub.ui`: controller de entrada para o catálogo.

## Testes e documentação

- Testes unitários JUnit 5: `src/test/java/ithub/ui/EquipamentoControllerTest.java`.
- Cinco cenários BDD Cucumber: `src/test/resources/features/equipamento.feature`.
- Plano de testes: [docs/testes/plano-de-testes.md](docs/testes/plano-de-testes.md).
- Evidências de execução: [docs/testes/evidencias/execucao-2026-11-30.md](docs/testes/evidencias/execucao-2026-11-30.md).

O controller é uma camada Java, não um servidor HTTP; persistência, endpoints REST e processamento real de pagamentos não estão incluídos.
