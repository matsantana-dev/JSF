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
 * @author aluno
 */
@Named(value="individuo")
@SessionScoped
public class Individuo implements Serializable {
    
    private int codigo;
    private String nome;
    private double altura;

    public Individuo() {
    }

    public Individuo(int codigo, String nome, double altura) {
        this.codigo = codigo;
        this.nome = nome;
        this.altura = altura;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }
    
    public void carregar(Individuo d) {
        this.codigo = d.codigo;
        this.nome = d.nome;
        this.altura = d.altura;
    }
}
