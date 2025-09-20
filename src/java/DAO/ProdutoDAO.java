/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Produto;
import util.Conexao;

/**
 *
 * @author PTOLEDO
 */
public class ProdutoDAO {

    public void cadastrar(Produto p) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexao();
        PreparedStatement comando = con.prepareStatement("insert into produtos (nome_time, preco, tamanhos, quantidade_estoque,material, ano_temporada, categoria, descricao_detalhada,numero_jogador, nome_jogador ) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
        comando.setString(1, p.getNome_time());
        comando.setDouble(2, p.getPreco());
        comando.setString(3,p.getTamanhos());
        comando.setInt(4,p.getQuantidade_estoque());
        comando.setString(5,p.getMaterial());
        comando.setInt(6,p.getAno_temporada());
        comando.setString(7,p.getCategoria());
        comando.setString(8,p.getDescricao_detalhada());
        comando.setString(9,p.getNumero_jogador());
        comando.setString(10,p.getNome_jogador());
        comando.executeUpdate();
        con.close();
    }
    
    public void deletar(Produto p) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexao();
        PreparedStatement comando = con.prepareStatement("delete from produtos where id = ?");
        comando.setInt(1, p.getId());
        comando.execute();
        con.close();
    }
    
    public void atualizar(Produto p) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexao();
        PreparedStatement comando = con.prepareStatement("update produtos set tamanhos = ? where id = ?");
        comando.setString(1, p.getTamanhos());
        comando.setInt(2, p.getId());
        comando.execute();
        con.close();
    }

    public Produto consultarPorId(Produto p) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexao();
        PreparedStatement comando = con.prepareStatement("select * from produtos where id= ?");
        comando.setInt(1, p.getId());
        ResultSet rs = comando.executeQuery();
        Produto prod = new Produto();
        if (rs.next()){
            prod.setId(rs.getInt("id"));
            prod.setNome_time(rs.getString("nome_time")); 
            prod.setPreco(rs.getDouble("preco"));
            prod.setTamanhos(rs.getString("tamanhos"));
            prod.setQuantidade_estoque(rs.getInt("quantidade_estoque"));
            prod.setMaterial(rs.getString("material"));
            prod.setAno_temporada(rs.getInt("ano_temporada"));
            prod.setCategoria(rs.getString("categoria"));
            prod.setDescricao_detalhada(rs.getString("descricao_detalhada"));
            prod.setNumero_jogador(rs.getString("numero_jogador"));
            prod.setNome_jogador(rs.getString("nome_jogador"));

        }        
        return prod;
    }
    
    
    public List<Produto> consultarTodos() throws ClassNotFoundException, SQLException {
    Connection con = Conexao.getConexao();
    PreparedStatement comando = con.prepareStatement("SELECT * FROM produtos");
    ResultSet rs = comando.executeQuery();

    List<Produto> lprod = new ArrayList<>();
    while (rs.next()) {
        Produto prod = new Produto();
        prod.setId(rs.getInt("id"));
        prod.setNome_time(rs.getString("nome_time"));
        prod.setPreco(rs.getDouble("preco"));
        prod.setTamanhos(rs.getString("tamanhos"));
        prod.setQuantidade_estoque(rs.getInt("quantidade_estoque"));
        prod.setMaterial(rs.getString("material"));
        prod.setAno_temporada(rs.getInt("ano_temporada"));
        prod.setCategoria(rs.getString("categoria"));
        prod.setDescricao_detalhada(rs.getString("descricao_detalhada"));
        prod.setNumero_jogador(rs.getString("numero_jogador"));
        prod.setNome_jogador(rs.getString("nome_jogador"));
        lprod.add(prod);
    }
    return lprod;
}
}
