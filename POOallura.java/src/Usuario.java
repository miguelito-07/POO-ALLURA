public class Usuario {

    private Long id;
    private String nome;
    private String CPF;
    private String email;
    private String senha;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCPF() {
        return CPF;
    }
    public void setCPF(String cPF) {
        CPF = cPF;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getSenha() {
        return senha;
    }
    public void setSenha(String senha) {
        this.senha = senha;
    }

    public void exibirDetalhes() {
        System.out.println("=== DETALHES DO USUÁRIO ===");
        System.out.println("id:" + id);
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + CPF);
        System.out.println("Email: " + email);
        System.out.println("senha: " + senha);

    }

    
}
