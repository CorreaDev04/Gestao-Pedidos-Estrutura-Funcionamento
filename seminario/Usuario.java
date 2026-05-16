package seminario;

abstract class Usuario { //herança e encapsulamento
    private String nome; // final para não mudar o nome depois de instanciado
    private String email;

    public Usuario(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public abstract void exibirInfo(); // Polimorfismo
}
