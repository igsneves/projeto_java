<style>
    body {
        background-color: #061c41; /* azul escuro */
        font-family: Arial, sans-serif;
        color: white;
        padding: 20px;
    }

    h1 {
        margin-bottom: 20px;
    }
    
    #id_carrinho{
        color: #002db3;
    }
    
    .produto-container {
        background-color: white;
        color: black;
        padding: 15px 20px;
        margin-bottom: 20px;
        border-radius: 10px;
        box-shadow: 0px 0px 10px rgba(0,0,0,0.2);
    }

    .produto-container strong {
        font-size: 18px;
    }

    .botao_excluir {
        background-color: #002db3;
        color: white;
        border: none;
        padding: 6px 12px;
        border-radius: 5px;
        margin-top: 10px;
        cursor: pointer;
    }

    .botao_excluir:hover {
        background-color: #001f7a;
    }

    .form_tamanho {
        margin-top: 10px;
    }

    .form_tamanho select{
        margin-top: 5px;
        margin-right: 10px;
    }
    .form_tamanho button {
        margin-top: 5px;
        margin-right: 10px;
    }

    .voltar_btn {
        background-color: #0066ff;
        color: white;
        padding: 8px 16px;
        border: none;
        border-radius: 5px;
        float: right;
        margin-bottom: 20px;
        cursor: pointer;
    }

    .voltar_btn:hover {
        background-color: #0052cc;
    }
</style>

<%@ page import="java.util.List" %> 
<%@ page import="model.Produto" %>

<!-- Botão de voltar -->
<button class="voltar_btn" onclick="window.location.href='index.html'">Voltar</button>

<h1>Produtos no Carrinho:</h1>

<%
    List<Produto> produtos = (List<Produto>) request.getAttribute("listaProdutos");
    if (produtos != null && !produtos.isEmpty()) {
        for (Produto p : produtos) {
%>

    <div class="produto-container">
        <h1 id="id_carrinho"><strong>ID: <%= p.getId()%></strong></h1>
        <p><strong><%= p.getNome_time() %></strong></p>
        <p>Valor: R$ <%= String.format("%.2f", p.getPreco()) %></p>
        <p>Tamanho escolhido: <%= p.getTamanhos() %></p>

        <!-- Botão que revela o formulário de atualização -->
        <button type="button" class="botao_excluir" id="btn_atualizar-<%= p.getId() %>" onclick="mostrarFormulario('<%= p.getId() %>')">Atualizar</button>

        <!-- Botão de atualização -->
        <form id="form_tamanho-<%= p.getId() %>" action="ControleProduto" method="post" style="display:none; margin-top: 10px;" class="form_tamanho">
            <input type="hidden" name="op" value="ATUALIZAR_TAMANHO">
            <input type="hidden" name="id" value="<%= p.getId() %>">
            <label for="tamanhoSelecionado">Novo Tamanho:</label>
            <select name="tamanhoSelecionado" required>
                <option value="">Selecione</option>
                <option value="P">P</option>
                <option value="M">M</option>
                <option value="G">G</option>
                <option value="GG">GG</option>
            </select>
            <button type="submit" class="botao_atualizar">Atualizar</button>
        </form>

        <!-- Botão Excluir -->
        <form action="ControleProduto" method="post" style="display:inline;">
            <input type="hidden" name="op" value="DELETAR">
            <input type="hidden" name="id" value="<%= p.getId() %>">
            <button type="submit" class="botao_excluir">Excluir</button>
        </form>
    </div>

<%
        }
    } else {
%>
    <p>Nenhum produto no carrinho.</p>
<%
    }
%>

<script>
    function mostrarFormulario(id) {
        const form = document.getElementById("form_tamanho-" + id);
        const botao = document.getElementById("btn_atualizar-" + id);
        if (form && botao) {
            form.style.display = "block";
            botao.style.display = "none"; 
        }
    }
</script>








