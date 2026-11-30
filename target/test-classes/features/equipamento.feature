# language: pt
Funcionalidade: Gerenciar o catálogo de equipamentos
  Como operador da plataforma
  Quero controlar o cadastro e a disponibilidade dos equipamentos
  Para que apenas itens aprovados sejam oferecidos para locação

  Cenário: Cadastrar equipamento aguardando auditoria
    Dado um catálogo vazio
    Quando cadastro "EQ-001" na categoria "Ferramentas"
    Então o equipamento "EQ-001" fica com status "PENDENTE_AUDITORIA"

  Cenário: Aprovar equipamento após auditoria
    Dado o equipamento "EQ-002" está pendente de auditoria
    Quando aprovo a auditoria de "EQ-002"
    Então o equipamento "EQ-002" fica com status "DISPONIVEL"

  Cenário: Listar somente equipamentos aprovados
    Dado um item pendente "EQ-PEND" e um item disponível "EQ-OK"
    Quando consulto os equipamentos disponíveis
    Então a lista contém "EQ-OK" e não contém "EQ-PEND"

  Cenário: Filtrar equipamentos disponíveis por categoria
    Dado itens disponíveis nas categorias "Ferramentas" e "Fotografia"
    Quando filtro a categoria "Ferramentas"
    Então o resultado contém apenas o equipamento "EQ-FERRAMENTA"

  Cenário: Retirar equipamento da lista de disponíveis
    Dado o equipamento "EQ-INDISP" está aprovado
    Quando marco "EQ-INDISP" como indisponível
    Então o equipamento "EQ-INDISP" fica indisponível e some da lista
