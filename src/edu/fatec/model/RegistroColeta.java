package edu.fatec.model;

import java.time.LocalDate;

public class RegistroColeta {

    private long id;
    private String nomeMotorista;
    private String cpf;
    private String telefone;
    private String material;
    private double peso;
    private LocalDate dataColeta = LocalDate.now();
    private Ecoponto ecoponto = new Ecoponto();

    public RegistroColeta(){

    }

    public long getId(){
        return this.id;
    }

    public void setId(long valor){
        this.id = valor;
    }

    public String getNomeMotorista(){
        return this.nomeMotorista;
    }

    public void setNomeMotorista(String valor){
        this.nomeMotorista = valor;
    }

    public String getCpf(){
        return this.cpf;
    }

    public void setCpf(String valor){
        this.cpf = valor;
    }

    public String getTelefone(){
        return this.telefone;
    }

    public void setTelefone(String valor){
        this.telefone = valor;
    }

    public String getMaterial(){
        return this.material;
    }

    public void setMaterial(String valor){
        this.material = valor;
    }

    public double getPeso(){
        return this.peso;
    }

    public void setPeso(double valor){
        this.peso = valor;
    }

    public LocalDate getDataColeta(){
        return this.dataColeta;
    }

    public void setDataColeta(LocalDate valor){
        this.dataColeta = valor;
    }

    public Ecoponto getEcoponto(){
        return this.ecoponto;
    }

    public void setEcoponto(Ecoponto valor){
        this.ecoponto = valor;
    }

    @Override
    public String toString() {
        return String.format(
                "Registro Coleta%n" +
                        "ID: %d%n" +
                        "Motorista: %s%n" +
                        "CPF: %s%n" +
                        "Telefone: %s%n" +
                        "Material: %s%n" +
                        "Peso: %.2f kg%n" +
                        "Data: %s%n" +
                        "Ecoponto: %s%",
                id, nomeMotorista, cpf, telefone, material, peso, dataColeta,
                (ecoponto != null ? ecoponto.getNome() : "Não Informado"));
    }
}
