/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import model.Banco;
import model.Individuo;

/**
 *
 * @author aluno
 */
@Named(value="individuoDAO")
@SessionScoped//define a visisbilidade do bean com sendo de sessão
public class IndividuoDAO implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private ArrayList<Individuo> lista;
    
    public IndividuoDAO() {
        this.lista = new ArrayList<>();
    }

    
    public ArrayList<Individuo> getLista() {
        return lista;
    }

    public void setLista(ArrayList<Individuo> lista) {
        this.lista = lista;
    }
    
    public void gravar(Individuo ind)throws Exception{
        Banco banco;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Insert into individuo(nome,altura) values(?,?)");
            banco.comando.setString(1, ind.getNome());
            banco.comando.setDouble(2, ind.getAltura());
            banco.comando.executeUpdate();

            Banco.conexao.close();
            
            ind.setCodigo(0);
            ind.setNome("");
            ind.setAltura(0.0);
        } catch (Exception ex) {
            throw new Exception("Erro ao gravar() indivíduo: " + ex.getMessage());
        }    
    }
    
    public void listar() throws Exception {
        Banco banco;
        Individuo obj=null;
        try {
            banco = new Banco();
            // cria um resultset navegável
            banco.comando = Banco.conexao.prepareStatement("Select codigo,nome,altura from individuo");
            banco.tabela = banco.comando.executeQuery();
            this.lista.clear();
            while(banco.tabela.next()){
                obj = new Individuo();
                obj.setCodigo(banco.tabela.getInt(1));
                obj.setNome(banco.tabela.getString(2));
                obj.setAltura(banco.tabela.getDouble(3));
                this.lista.add(obj);
            }
            Banco.conexao.close();
            
        } catch (Exception ex) {
            throw new Exception("Erro de consultar " + ex.getMessage());
        }
    }
    
    public void remover(Individuo ind)throws Exception{
        Banco banco;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Delete from individuo where codigo = ?");
            banco.comando.setInt(1, ind.getCodigo());
            banco.comando.executeUpdate();

            Banco.conexao.close();
            this.listar();
        } catch (Exception ex) {
            throw new Exception("Erro ao remover() indivíduo: " + ex.getMessage());
        }    
    }
    
    public void alterar(Individuo ind)throws Exception{
        Banco banco;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Update individuo set nome = ?, altura = ? where codigo = ?");
            banco.comando.setString(1, ind.getNome());
            banco.comando.setDouble(2, ind.getAltura());
            banco.comando.setInt(3, ind.getCodigo());
            banco.comando.executeUpdate();

            Banco.conexao.close();
            this.listar();
        } catch (Exception ex) {
            throw new Exception("Erro ao alterar() indivíduo: " + ex.getMessage());
        }    
    }
}
