package edu.fatec.model;

public class Ecoponto {

    private long id;
    private String nome;
    private String bairro;
    private String endereco;
    private String tipoResiduo;
    private double capacidadeMaxima;
    private String horarioFuncionamento;
    private String status;

    public Ecoponto(){

    }

    public long getId(){
        return this.id;
    }

    public void setId(long valor){
        this.id = valor;
    }

    public String getNome(){
        return this.nome;
    }

    public void setNome(String valor){
        this.nome = valor;
    }

    public String getBairro(){
        return this.bairro;
    }

    public void setBairro(String valor){
        this.bairro = valor;
    }

    public String getEndereco(){
        return this.endereco;
    }

    public void setEndereco(String valor){
        this.endereco = valor;
    }

    public String getTipoResiduo(){
        return this.tipoResiduo;
    }

    public void setTipoResiduo(String valor){
        this.tipoResiduo = valor;
    }

    public double getCapacidadeMaxima(){
        return this.capacidadeMaxima;
    }

    public void setCapacidadeMaxima(double valor){
        this.capacidadeMaxima = valor;
    }

    public String getHorarioFuncionamento(){
        return this.horarioFuncionamento;
    }

    public void setHorarioFuncionamento(String valor){
        this.horarioFuncionamento = valor;
    }

    public String getStatus(){
        return this.status;
    }

    public void setStatus(String valor){
        this.status = valor;
    }
    
 @Override
    public String toString() {
        return nome + " - " + bairro;
    }
}
