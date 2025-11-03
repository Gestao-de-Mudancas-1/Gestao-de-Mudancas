<%@ page import="java.util.*, model.Pessoa" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Lista de Pessoas</title></head>
<body>
    <h2>Pessoas Cadastradas</h2>
    <table border="1">
        <tr><th>ID</th><th>Nome</th><th>Cargo</th><th>Email</th></tr>
        <%
            List<Pessoa> pessoas = (List<Pessoa>) request.getAttribute("pessoas");
            if (pessoas != null) {
                for (Pessoa p : pessoas) {
        %>
        <tr>
            <td><%= p.getId() %></td>
            <td><%= p.getNome() %></td>
            <td><%= p.getCargo() %></td>
            <td><%= p.getEmail() %></td>
        </tr>
        <%      }
            } else {
        %>
        <tr><td colspan="4">Nenhuma pessoa encontrada.</td></tr>
        <% } %>
    </table>
</body>
</html>
