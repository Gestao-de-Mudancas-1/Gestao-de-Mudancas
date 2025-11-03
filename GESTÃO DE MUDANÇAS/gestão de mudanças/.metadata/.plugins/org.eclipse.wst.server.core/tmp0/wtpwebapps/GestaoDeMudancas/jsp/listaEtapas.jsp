<%@ page import="java.util.*, model.Etapa" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Etapas da Mudança</title></head>
<body>
    <h2>Etapas da Mudança</h2>
    <table border="1">
        <tr><th>ID</th><th>Descrição</th><th>Data Prevista</th><th>Status</th></tr>
        <%
            List<Etapa> etapas = (List<Etapa>) request.getAttribute("etapas");
            if (etapas != null) {
                for (Etapa e : etapas) {
        %>
        <tr>
            <td><%= e.getId() %></td>
            <td><%= e.getDescricao() %></td>
            <td><%= e.getDataPrevista() %></td>
            <td><%= e.getStatus() %></td>
        </tr>
        <%      }
            } else {
        %>
        <tr><td colspan="4">Nenhuma etapa encontrada.</td></tr>
        <% } %>
    </table>
</body>
</html>
