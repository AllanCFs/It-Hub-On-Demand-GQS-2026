package ithub.domain;

public class Usuario {
    private String id;
    private String nome;
    private String documento;
    private double latitude;
    private double longitude;
    private double reputacao;
    private boolean ativo;

    public Usuario(String id, String nome, String documento, double latitude, double longitude) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do usuário é obrigatório.");
        }
        if (documento == null || documento.isBlank()) {
            throw new IllegalArgumentException("Documento é obrigatório.");
        }
        this.id = id;
        this.nome = nome;
        this.documento = documento;
        this.latitude = latitude;
        this.longitude = longitude;
        this.reputacao = 5.0; // Nota inicial padrão na plataforma
        this.ativo = true;
    }

    public String getId() { return id; }
    public String getNome() { return nome; }
    public String getDocumento() { return documento; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public double getReputacao() { return reputacao; }
    public boolean isAtivo() { return ativo; }

    public void setReputacao(double reputacao) {
        if (reputacao < 0.0 || reputacao > 5.0) {
            throw new IllegalArgumentException("A reputação deve estar entre 0.0 e 5.0.");
        }
        this.reputacao = reputacao;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}