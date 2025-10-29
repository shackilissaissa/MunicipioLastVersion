package teste1.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name="usuario")
public class usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String nuit;
    private String bairro;
    private String telefone;
    private String email;
    private String senha;
    private String bi;



    public usuario() {

    }

    public usuario(Long id, String nome, String nuit, String bairro, String telefone, String email, String senha, String bi) {
        this.id = id;
        this.nome = nome;
        this.nuit = nuit;
        this.bairro = bairro;
        this.telefone = telefone;
        this.email = email;
        this.senha = senha;
        this.bi = bi;
    }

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

    public String getNuit() {
        return nuit;
    }

    public void setNuit(String nuit) {
        this.nuit = nuit;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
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

    public String getBi() {
        return bi;
    }

    public void setBi(String bi) {
        this.bi = bi;
    }
}
