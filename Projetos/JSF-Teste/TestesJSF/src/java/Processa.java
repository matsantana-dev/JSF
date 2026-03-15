/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */


import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;

/**
 *
 * @author matheus
 */
@Named(value = "processa")
@SessionScoped
public class Processa implements Serializable{
    private static final long serialVersionUID = 1L;
    
 @Inject
 private Pessoa pessoa; //captura o Beans que está na memória, o o inject pode ser utilizado dentro de um bean
    
    public void mudaPessoa()
    {
        pessoa.setNome("Mudando objeto com um inject. CDI");
    }
    
    public void mudaPessoa(Pessoa p)
    {
        p.setNome("Muda o objeto através de passagem de parâmetros.");
    }
}
