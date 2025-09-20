/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import DAO.ProdutoDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;
import model.Produto;

/**
 *
 * @author alunocmc
 */
@WebServlet(name = "ControleProduto", urlPatterns = {"/ControleProduto"})
public class CRUDFunções extends HttpServlet {
     @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
            response.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = response.getWriter()) {
            String op = request.getParameter("op");
            ProdutoDAO pdao = new ProdutoDAO();
            Produto p = new Produto();
            String mensagem = "";
            
            if (op.equals("Adicionar")) {
                String des = request.getParameter("txtdescricao");
                double preco = Double.parseDouble(request.getParameter("txtpreco"));
                int estoque = Integer.parseInt(request.getParameter("txtestoque"));
                String material = request.getParameter("txtmaterial");
                int ano = Integer.parseInt(request.getParameter("txtano"));
                String categoria = request.getParameter("txtcategoria");
                String descDetalhada = request.getParameter("txtdescdetalhada");
                String numeroJogador = request.getParameter("txtnumero");
                String nomeJogador = request.getParameter("txtnome");
                String tamanhos = request.getParameter("tamanhos");
                p.setNome_time(des);
                p.setPreco(preco);
                p.setTamanhos(tamanhos);
                p.setQuantidade_estoque(estoque);
                p.setMaterial(material);
                p.setAno_temporada(ano);
                p.setCategoria(categoria);
                p.setDescricao_detalhada(descDetalhada);
                p.setNumero_jogador(numeroJogador);
                p.setNome_jogador(nomeJogador);
                p.setTamanhos(tamanhos);
                try {
                    pdao.cadastrar(p);
                    mensagem = "Cadastrado com sucesso.";
                } catch (ClassNotFoundException | SQLException ex) {
                    mensagem = "ERRO: " + ex.getMessage();
                }
                request.setAttribute("msg", mensagem);
                request.getRequestDispatcher("resultadocadastrar.jsp").forward(request, response);
            }

            else if (op.equals("DELETAR")) {
                try {
                    int id = Integer.parseInt(request.getParameter("id"));
                    Produto produto = new Produto();
                    produto.setId(id);

                    pdao.deletar(produto);
                    List<Produto> listaAtualizada = pdao.consultarTodos();
                    request.setAttribute("listaProdutos", listaAtualizada);
                    request.getRequestDispatcher("carrinho.jsp").forward(request, response);
                } catch (ClassNotFoundException | SQLException ex) {
                    request.setAttribute("msg", "Erro ao deletar produto: " + ex.getMessage());
                    request.getRequestDispatcher("resultadocadastrar.jsp").forward(request, response);
                }
            }
            else if (op.equals("ATUALIZAR_TAMANHO")) {
                int id = Integer.parseInt(request.getParameter("id"));
                String novoTamanho = request.getParameter("tamanhoSelecionado");

                Produto produto = new Produto();
                produto.setId(id);
                produto.setTamanhos(novoTamanho);

                try {
                    pdao.atualizar(produto); 
                    request.setAttribute("mensagem", "Tamanho atualizado com sucesso!");
                } catch (ClassNotFoundException | SQLException ex) {
                    ex.printStackTrace();
                    request.setAttribute("mensagem", "Erro ao atualizar tamanho: " + ex.getMessage());
                }
                try {
                    List<Produto> listaAtualizada = pdao.consultarTodos();
                    request.setAttribute("listaProdutos", listaAtualizada);
                    request.getRequestDispatcher("carrinho.jsp").forward(request, response);
                } catch (ClassNotFoundException | SQLException ex) {
                    request.setAttribute("msg", "Erro ao carregar carrinho: " + ex.getMessage());
                    request.getRequestDispatcher("resultadocadastrar.jsp").forward(request, response);
                }
            }

            else if (op.equals("DETALHES DO PRODUTO")) {
            String id_digitado = request.getParameter("campoTexto");
            try {
                int id = Integer.parseInt(id_digitado);
                p.setId(id);
                Produto resultado = pdao.consultarPorId(p);
                if (resultado != null && resultado.getNome_time()!= null) {
                    mensagem = "<h2>Detalhes do Produto</h2>"
                            + "<p><strong>Descrição:</strong> " + resultado.getNome_time()+ "</p>"
                            + "<p><strong>Preço:</strong> R$ " + resultado.getPreco() + "</p>"
                            + "<p><strong>Tamanhos:</strong> " + resultado.getTamanhos() + "</p>"
                            + "<p><strong>Estoque:</strong> " + resultado.getQuantidade_estoque() + "</p>"
                            + "<p><strong>Material:</strong> " + resultado.getMaterial() + "</p>"
                            + "<p><strong>Ano:</strong> " + resultado.getAno_temporada() + "</p>"
                            + "<p><strong>Categoria:</strong> " + resultado.getCategoria() + "</p>"
                            + "<p><strong>Descrição Detalhada:</strong> " + resultado.getDescricao_detalhada() + "</p>"
                            + "<p><strong>Número do Jogador:</strong> " + resultado.getNumero_jogador() + "</p>"
                            + "<p><strong>Nome do Jogador:</strong> " + resultado.getNome_jogador() + "</p>";
                } else {
                    mensagem = "<p>Produto não encontrado.</p>";
                }
            } catch (ClassNotFoundException | SQLException ex) {
                mensagem = "<p>Erro: " + ex.getMessage() + "</p>";
            }
                request.setAttribute("msg", mensagem);
                request.getRequestDispatcher("resultadocadastrar.jsp").forward(request, response);

            }else if (op.equals("VerCarrinho")) {
                try {
                    List<Produto> lista = pdao.consultarTodos();
                    request.setAttribute("listaProdutos", lista);
                    request.getRequestDispatcher("carrinho.jsp").forward(request, response);
                } catch (ClassNotFoundException | SQLException ex) {
                    request.setAttribute("msg", "Erro ao carregar carrinho: " + ex.getMessage());
                    request.getRequestDispatcher("resultadocadastrar.jsp").forward(request, response);
                }
            }
        }
    }
}
