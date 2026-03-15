/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import model.Banco;
import model.Cliente;

@Named(value = "clienteDAO")
@SessionScoped
public class ClienteDAO implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<Cliente> lista;

    public ClienteDAO() {
        lista = new ArrayList<>();
    }

    public List<Cliente> getLista() {
        return lista;
    }

    public void setLista(List<Cliente> lista) {
        this.lista = lista;
    }

    public void gravar(Cliente cliente) throws Exception {
        Banco banco;

        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Insert into cliente(nome, idade) values (?,?)");
            banco.comando.setString(1, cliente.getNome());
            banco.comando.setInt(2, cliente.getIdade());
            banco.comando.executeUpdate();

            Banco.conexao.close();
            cliente.setCodigo(0);
            cliente.setNome("");
            cliente.setIdade(0);
            listar();
        } catch (Exception ex) {
            throw new Exception("Erro ao gravar() Cliente: " + ex.getMessage());
        }
    }

    public void alterar(Cliente cliente) throws Exception {
        Banco banco;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Update cliente set nome=?, idade=? where codigo =?");
            banco.comando.setString(1, cliente.getNome());
            banco.comando.setInt(2, cliente.getIdade());
            banco.comando.setInt(3, cliente.getCodigo());
            banco.comando.executeUpdate();
            Banco.conexao.close();
          listar();
        } catch (Exception ex) {
            throw new Exception("Erro ao alterar Cliente: " + ex.getMessage());
        }
    }

    public void remover(Cliente cliente) throws Exception {
        Banco banco;
 
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement("Delete from cliente where codigo =?");
            banco.comando.setInt(1, cliente.getCodigo());
            banco.comando.executeUpdate();
            Banco.conexao.close();
             listar();
        } catch (Exception ex) {
            throw new Exception("Erro ao remover Cliente: " + ex.getMessage());
        }
    }

    public Cliente preencher(int codigo) throws Exception {
        Banco banco;
        Cliente cliente = null;
        try {
            banco = new Banco();
            banco.comando = Banco.conexao.prepareStatement(
                    "Select codigo,nome,idade from cliente where codigo=?");
            banco.comando.setInt(1, codigo);
            banco.tabela = banco.comando.executeQuery();
            if ((banco.tabela != null) && (banco.tabela.next())) {
                cliente = new Cliente();
                cliente.setCodigo(banco.tabela.getInt(1));
                cliente.setNome(banco.tabela.getString(2));
                cliente.setIdade(banco.tabela.getInt(3));
            }
            Banco.conexao.close();
            return (cliente);
        } catch (Exception ex) {
            throw new Exception("Erro ao listar: " + ex.getMessage());
        }
    }

    public void listar() throws Exception {
        Banco banco;
        Cliente cliente;
        try {
            banco = new Banco();
            
          //  if ((parteNome == null) || (parteNome.isEmpty())) {
                banco.comando = Banco.conexao.prepareStatement("Select codigo, nome,idade from cliente order by nome");
          //  } else {
      //          banco.comando = Banco.conexao.prepareStatement("Select codigo, nome,idade from cliente where nome ilike ?");
       //         banco.comando.setString(1, "%" + parteNome + "%");
      //      }
            banco.tabela = banco.comando.executeQuery();
            lista.clear();
            while (banco.tabela.next()) {
                cliente = new Cliente();
                cliente.setCodigo(banco.tabela.getInt(1));
                cliente.setNome(banco.tabela.getString(2));
                cliente.setIdade(banco.tabela.getInt(3));
                lista.add(cliente);
            }
            banco.tabela.close();
            Banco.conexao.close();
        } catch (Exception ex) {
            throw new Exception("Erro de consultar " + ex.getMessage());
        }
    }
}
