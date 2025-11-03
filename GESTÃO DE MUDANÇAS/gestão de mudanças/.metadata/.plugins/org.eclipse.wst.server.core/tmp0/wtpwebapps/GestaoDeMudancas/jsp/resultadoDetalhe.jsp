<%@ page import="model.Resultado" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Resultado da Mudança</title>
</head>
<body>
    <h2>Resultado da Mudança</h2>

    <%
        Resultado r = (Resultado) request.getAttribute("resultado");
        if (r != null) {
    %>
        <p><strong>ID:</strong> <%= r.getId() %></p>
        <p><strong>Sucesso:</strong> <%= r.isSucesso() ? "Sim" : "Não" %></p>
        <p><strong>Falhas:</strong> <%= r.getFalhas() %></p>
        <p><strong>Efeitos Colaterais:</strong> <%= r.getEfeitosColaterais() %></p>
        <p><strong>Recomendações:</strong> <%= r.getRecomendacoes() %></p>
    <%
        } else {
    %>
        <p>Nenhum resultado encontrado para esta mudança.</p>
    <%
        }
    %>

    <p><a href="../index.jsp">Voltar ao Início</a></p>
</body>
</html>
