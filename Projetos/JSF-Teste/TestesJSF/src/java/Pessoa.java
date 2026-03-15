/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;




/**
 *
 * @author matheus
 */

@Named(value = "pessoa")
@SessionScoped
public class Pessoa implements Serializable{
    private static final long serialVersionUID = 1L;
    
    private String nome;
    private int idade;
    private int estimativa;

    public Pessoa(){
        this.nome="Matheus";
        this.idade=18;
        this.estimativa=60;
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

    public int getEstimativa() {
        return estimativa;
    }

    public void setEstimativa(int estimativa) {
        this.estimativa = estimativa;
    }
    public void calcular(){
        this.estimativa= 2*this.idade;
    }
}
