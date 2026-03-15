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
import model.Pessoa;

@Named(value="pessoaDAO")
@SessionScoped
public class PessoaDAO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private ArrayList<Pessoa> lista;
    
    public PessoaDAO() {
        this.lista = new ArrayList<>();
    }

    
    public ArrayList<Pessoa> getLista() {
        return lista;
    }

    public void setLista(ArrayList<Pessoa> lista) {
        this.lista = lista;
    }
    
    public void gravar(Pessoa obj)throws Exception{
        Banco banco;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Insert into pessoa(nome, datanasc, altura) values(?, ?, ?)");
            banco.comando.setString(1, obj.getNome());
            banco.comando.setDate(2, new java.sql.Date(obj.getDatanasc().getTime()));
            banco.comando.setDouble(3, obj.getAltura());
            banco.comando.executeUpdate();

            Banco.conexao.close();
            
            obj.setCodigo(0);
            obj.setNome("");
            obj.setAltura(0.0);
        } catch (Exception ex) {
            throw new Exception("Erro ao gravar() pessoinha: " + ex.getMessage());
        }    
    }
    
    public void alterar(Pessoa obj)throws Exception{
        Banco banco;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Update pessoa set nome = ?, datanasc = ?, altura = ? where codigo = ?");
            banco.comando.setString(1, obj.getNome());
            banco.comando.setDate(2, new java.sql.Date(obj.getDatanasc().getTime()));
            banco.comando.setDouble(3, obj.getAltura());
            banco.comando.setInt(4, obj.getCodigo());
            banco.comando.executeUpdate();

            Banco.conexao.close();
            this.listar();
        } catch (Exception ex) {
            throw new Exception("Erro ao alterar() pessua: " + ex.getMessage());
        }    
    }
    
    public void remover(Pessoa obj)throws Exception{
        Banco banco;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Delete from pessoa where codigo = ?");
            banco.comando.setInt(1, obj.getCodigo());
            banco.comando.executeUpdate();

            Banco.conexao.close();
            this.listar();
        } catch (Exception ex) {
            throw new Exception("Erro ao remover() person: " + ex.getMessage());
        }    
    }
    
    public void listar() throws Exception {
        Banco banco;
        Pessoa obj = null;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Select codigo, nome, datanasc, altura from pessoa");
            banco.tabela = banco.comando.executeQuery();
            this.lista.clear();
            while(banco.tabela.next()){
                obj = new Pessoa();
                obj.setCodigo(banco.tabela.getInt(1));
                obj.setNome(banco.tabela.getString(2));
                obj.setDatanasc(banco.tabela.getDate(3));
                obj.setAltura(banco.tabela.getDouble(4));
                this.lista.add(obj);
            }
            Banco.conexao.close();
            
        } catch (Exception ex) {
            throw new Exception("Erro de consultar " + ex.getMessage());
        }
    }
    
    public void listarMais(Pessoa obj) throws Exception {
        Banco banco;
        try {
            banco = new Banco();
            String nome = obj.getNome();
            banco.comando = Banco.conexao.prepareStatement("Select codigo, nome, datanasc, altura from pessoa where nome like ?");
            banco.comando.setString(1, "%" + nome + "%");
            banco.tabela = banco.comando.executeQuery();
            this.lista.clear();
            while(banco.tabela.next()){
                obj = new Pessoa();
                obj.setCodigo(banco.tabela.getInt(1));
                obj.setNome(banco.tabela.getString(2));
                obj.setDatanasc(banco.tabela.getDate(3));
                obj.setAltura(banco.tabela.getDouble(4));
                this.lista.add(obj);
            }
            Banco.conexao.close();
        } catch (Exception ex) {
            throw new Exception("Erro de consulta detalhada:" + ex.getMessage());
        }
    }
}
