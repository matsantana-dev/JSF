/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.util.Calendar;
import java.util.Date;

@Named(value="pessoa")
@SessionScoped
public class Pessoa implements Serializable {
    
    private int codigo;
    private String nome;
    private Date datanasc;
    private double altura;

    /**
     * @return the codigo
     */
    public int getCodigo() {
        return codigo;
    }

    /**
     * @param codigo the codigo to set
     */
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    /**
     * @return the nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * @param nome the nome to set
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * @return the datanasc
     */
    public Date getDatanasc() {
        return datanasc;
    }

    /**
     * @param datanasc the datanasc to set
     */
    public void setDatanasc(Date datanasc) {
        this.datanasc = datanasc;
    }

    /**
     * @return the altura
     */
    public double getAltura() {
        return altura;
    }

    /**
     * @param altura the altura to set
     */
    public void setAltura(double altura) {
        this.altura = altura;
    }
    
    public void carregar(Pessoa d) {
        this.codigo = d.codigo;
        this.nome = d.nome;
        this.datanasc = d.datanasc;
        this.altura = d.altura;
    }
    
    public int getIdade() {
        Calendar aux = Calendar.getInstance();
        aux.setTime(datanasc);
        Calendar hoje = Calendar.getInstance();
        
        int idade = hoje.get(Calendar.YEAR) - aux.get(Calendar.YEAR);
        
        if (hoje.get(Calendar.DAY_OF_YEAR) < aux.get(Calendar.DAY_OF_YEAR)) {
            idade--;
        }
        
        return idade;
    }

    public String getPesoIdeal() {
        double pesoIdeal = (altura * altura) * 25;
        DecimalFormat x = new DecimalFormat("#.##");
        return x.format(pesoIdeal);
    }
}
