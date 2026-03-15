



import java.io.Serializable;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import java.io.Serializable;



/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author matheus
 */
// Esta anotação inclui a classe no gerenciador de bean

@Named("testeBean") // Cria o que chamam como testeBean, e uso depois no index
@SessionScoped
public class TesteBean implements Serializable{
    private static final long serialVersionUID = 1L;
    
    private String nome;
    private int numero;

    public TesteBean() {
        nome = "Matheus S. F. Clementino";
        numero = 0;
    }

    public int getNumero() {
        return numero;
    }

    /**
     * @param numero the numero to set
     */
    public void setNumero(int numero) {
        if(numero <0)
        {
            String msg="O número deve ser maior do que zero."; 
            FacesMessage message = new FacesMessage(msg); 
            FacesContext context = FacesContext.getCurrentInstance(); 
            context.addMessage("formulario",message); 
        }
        else
            this.numero = numero;
        
    }

    public void incrementaNumero() {
        this.numero = numero + 1;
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
        if(nome.length()<2)
        {
            String msg="O nome deve ter mais de 2 caracteres."; 
            FacesMessage message = new FacesMessage(msg); 
            FacesContext context = FacesContext.getCurrentInstance(); 
            context.addMessage("formulario",message); 
        }
        else
        {
            this.nome = nome;
       }
    }
}
