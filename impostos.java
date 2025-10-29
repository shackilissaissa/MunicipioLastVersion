package teste1.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name="impostos")

public class impostos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String tipoImposto;
    private String estado;
    private  char dataInicial;
    private  char dataFinal;
    private  char dataPagamento;
    private  double valor;

    public impostos( String tipoImposto, String estado, char dataInicial, char dataFinal, char dataPagamento, float valor) {
       // this.id = id;
        this.tipoImposto = tipoImposto;
        this.estado = estado;
        this.dataInicial = dataInicial;
        this.dataFinal = dataFinal;
        this.dataPagamento = dataPagamento;
        this.valor = valor;
    }

    public impostos() {

    }


    public String getTipoImposto() {
        return tipoImposto;
    }

    public void setTipoImposto(String tipoImposto) {
        this.tipoImposto = tipoImposto;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public char getDataInicial() {
        return dataInicial;
    }

    public void setDataInicial(char dataInicial) {
        this.dataInicial = dataInicial;
    }

    public char getDataFinal() {
        return dataFinal;
    }

    public void setDataFinal(char dataFinal) {
        this.dataFinal = dataFinal;
    }

    public char getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(char dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(float valor) {
        this.valor = valor;
    }
}
