package teste1.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "recibos")
public class recibo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;
    private String nomeContribuinte;
    private String tipoImposto;
    private String propriedade;
    private String endereco;
    private String telefone;
    private String atendidoPor;
    private double valorTotal;

    private LocalDateTime dataHora;


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public String getNomeContribuinte() { return nomeContribuinte; }
    public void setNomeContribuinte(String nomeContribuinte) { this.nomeContribuinte = nomeContribuinte; }

    public String getTipoImposto() { return tipoImposto; }
    public void setTipoImposto(String tipoImposto) { this.tipoImposto = tipoImposto; }

    public String getPropriedade() { return propriedade; }
    public void setPropriedade(String propriedade) { this.propriedade = propriedade; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getAtendidoPor() { return atendidoPor; }
    public void setAtendidoPor(String atendidoPor) { this.atendidoPor = atendidoPor; }

    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
}
