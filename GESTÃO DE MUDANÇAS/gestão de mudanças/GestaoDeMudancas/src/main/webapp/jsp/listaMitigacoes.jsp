<%@ page import="java.util.*, model.Mitigacao" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Mitigações do Risco</title></head>
<body>
    <h2>Mitigações do Risco</h2>
    <table border="1">
        <tr><th>ID</th><th>Medida</th></tr>
        <%
            List<Mitigacao> medidas = (List<Mitigacao>) request.getAttribute("medidas");
            if (medidas != null) {
                for (Mitigacao m : medidas) {
        %>
        <tr>
            <td><%= m.getId() %></td>
            <td><%= m.getMedida() %></td>
        </tr>
        <%      }
            } else {
        %>
        <tr><td colspan="2">Nenhuma mitigação encontrada.</td></tr>
        <% } %>
    </table>
</body>
</html>
