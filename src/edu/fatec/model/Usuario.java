package edu.fatec.model;

public class Usuario {

    private long id;
    private String login;
    private String senha;
    private String nomeUsuario;
    private String perfil;
    private boolean ativo;

    public Usuario(){

    }

    public long getId(){
        return this.id;
    }

    public void setId(long valor){
        this.id = valor;
    }

    public String getLogin(){
        return this.login;
    }

    public void setLogin(String valor){
        this.login = valor;
    }

    public String getSenha(){
        return this.senha;
    }

    public String getNomeUsuario() { return this.nomeUsuario; }

    public void setNomeUsuario(String nome) { this.nomeUsuario = nome; }

    public void setSenha(String valor){
        this.senha = valor;
    }

    public String getPerfil(){
        return this.perfil;
    }

    public void setPerfil(String valor){
        this.perfil = valor;
    }

    public boolean getAtivo(){
        return this.ativo;
    }

    public void setAtivo(boolean valor){
        this.ativo = valor;
    }

}
