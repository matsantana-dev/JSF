/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;


import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;




/**
 *
 * @author matheus
 */
@Named(value = "cliente")
@SessionScoped
public class Cliente implements Serializable{
    private static final long serialVersionUID = 1L;
    
    private int codigo;
    private String nome;
    private int idade;

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    public void setCodigo(String c) {
        this.setCodigo(Integer.parseInt(c));
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
     public void setIdade(String idade) {
        this.setIdade(Integer.parseInt(idade));
    }
     public void carregar(Cliente obj) throws Exception {

        try {
            this.codigo = obj.codigo;
            this.nome = obj.nome;
            this.idade = obj.idade;
        } catch (Exception ex) {
            throw new Exception("Erro carregar Cliente:" + ex.getMessage());

        }
    }
    
}
