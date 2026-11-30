<<<<<<< HEAD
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
=======
# IT-Hub On-Demand
Marketplace B2B Hiperlocal para Locação Sob Demanda de Hardware Corporativo
Projeto desenvolvido para a disciplina de Gestão e Qualidade de Software (GQS — 2026) · Programa Ânima Hub.

Visão Geral do Projeto

O IT-Hub On-Demand conecta empresas que possuem equipamentos de TI, Design e Marketing ociosos (notebooks, servidores, estações de trabalho, equipamentos de rede) a empresas solicitantes com demandas temporárias de projeto.

Operando em um modelo asset-light (sem estoque próprio), a plataforma automatiza:

A auditoria técnica prévia dos ativos cadastrados;

A busca geoespacial por proximidade utilizando a Fórmula de Haversine;

A precificação dinâmica com descontos progressivos e take-rate regressivo;

O cálculo de frete hiperlocal sob demanda;

O split financeiro automatizado entre a comissão da plataforma e o repasse líquido ao locador.

# Integrantes: 
Allan Claudio

Flávio Augusto 

Nicholas Breno

Pedro Ramos

João Pedro Gangana
>>>>>>> 14a5f0bc8869c3c4092788e281c4027bd97da7f3
