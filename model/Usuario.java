package model;
public class Usuario{
    private static long contador = 1;
    private long id;
    private String nome;
    private String email;

    public Usuario(String nome, String email){
        this.id = contador++;
        this.nome = nome;
        this.email = email;
    }

    // getters e setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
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
}
