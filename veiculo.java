package teste1.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name="veiculo")
public class veiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nomeProprietario;
    private String marca;
    private String modelo;
    private String cor;
    private String ano;
    private String matricula;
    private float peso;
    private String combustivel;
    private String transmissao;
    private int capacidade;
    private String tipo;
    private String tituloProprietario;
    private String livrete;

    public veiculo( String nomeProprietario, String marca, String modelo, String cor, String ano, String matricula, float peso, String combustivel, String transmissao, int capacidade, String tipo, String tituloProprietario, String livrete) {
        
        this.nomeProprietario = nomeProprietario;
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.ano = ano;
        this.matricula = matricula;
        this.peso = peso;
        this.combustivel = combustivel;
        this.transmissao = transmissao;
        this.capacidade = capacidade;
        this.tipo = tipo;
        this.tituloProprietario = tituloProprietario;
        this.livrete = livrete;
    }

    public veiculo() {

    }

    public veiculo(String nomeProprietario, String marca, String modelo, String cor, String ano, String matricula, float peso, double valor) {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNomeProprietario() {
        return nomeProprietario;
    }

    public void setNomeProprietario(String nomeProprietario) {
        this.nomeProprietario = nomeProprietario;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getAno() {
        return ano;
    }

    public void setAno(String ano) {
        this.ano = ano;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    public String getCombustivel() {
        return combustivel;
    }

    public void setCombustivel(String combustivel) {
        this.combustivel = combustivel;
    }

    public String getTransmissao() {
        return transmissao;
    }

    public void setTransmissao(String transmissao) {
        this.transmissao = transmissao;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getTituloProprietario() {
        return tituloProprietario;
    }

    public void setTituloProprietario(String tituloProprietario) {
        this.tituloProprietario = tituloProprietario;
    }

    public String getLivrete() {
        return livrete;
    }

    public void setLivrete(String livrete) {
        this.livrete = livrete;
    }
}