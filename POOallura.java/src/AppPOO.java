public class AppPOO {
    public static void main(String[] args) {
        Usuario usuario1 = new Usuario();

        usuario1.setId(1L);
        usuario1.setNome("Miguel");
        usuario1.setCPF("70276940423");
        usuario1.setEmail("miguel@email.com");
        usuario1.setSenha("123abc");

        Usuario usuario2 = new Usuario();

        usuario2.setId(1L);
        usuario2.setNome("Júlia");
        usuario2.setCPF("09898009099");
        usuario2.setEmail("julia@email.com");
        usuario2.setSenha("abc123");

        usuario1.exibirDetalhes();
        usuario2.exibirDetalhes();

        // System.out.println("=== DETALHES DO USUÁRIO 1 ===");
        // System.out.println("id: " + usuario1.getId());
        // System.out.println("nome: " + usuario1.getNome());
        // System.out.println("CPF: " + usuario1.getCPF());
        // System.out.println("email: " + usuario1.getEmail());
        // System.out.println("senha: " + usuario1.getSenha());

        // System.out.println("=== DETALHES DO USUÁRIO 2 ===");
        // System.out.println("id: " + usuario2.getId());
        // System.out.println("nome: " + usuario2.getNome());
        // System.out.println("CPF: " + usuario2.getCPF());
        // System.out.println("email: " + usuario2.getEmail());
        // System.out.println("senha: " + usuario2.getSenha());
    }
}
