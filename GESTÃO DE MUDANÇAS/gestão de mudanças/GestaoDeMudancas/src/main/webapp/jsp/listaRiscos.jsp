<%@ page import="java.util.*, model.Risco" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Riscos da Mudança</title></head>
<body>
    <h2>Riscos da Mudança</h2>
    <table border="1">
        <tr><th>ID</th><th>Descrição</th></tr>
        <%
            List<Risco> riscos = (List<Risco>) request.getAttribute("riscos");
            if (riscos != null) {
                for (Risco r : riscos) {
        %>
        <tr>
            <td><%= r.getId() %></td>
            <td><%= r.getDescricao() %></td>
        </tr>
        <%      }
            } else {
        %>
        <tr><td colspan="2">Nenhum risco encontrado.</td></tr>
        <% } %>
    </table>
</body>
</html>
