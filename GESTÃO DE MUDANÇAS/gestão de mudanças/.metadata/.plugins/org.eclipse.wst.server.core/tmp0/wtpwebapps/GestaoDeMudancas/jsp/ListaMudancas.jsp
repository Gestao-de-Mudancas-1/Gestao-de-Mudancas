<%@ page import="java.util.*, model.Mudanca" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Lista de Mudanças</title>
</head>
<body>
    <h2>Mudanças Registradas</h2>
    <table border="1">
        <tr>
            <th>ID</th>
            <th>Descrição</th>
            <th>Justificativa</th>
            <th>Tipo</th>
            <th>Impacto</th>
            <th>Urgência</th>
            <th>Data</th>
        </tr>
    <%
    List<Mudanca> mudancas = (List<Mudanca>) request.getAttribute("mudancas");
    if (mudancas != null) {
        for (Mudanca m : mudancas) {
%>
<tr>
    <td><%= m.getId() %></td>
    <td><%= m.getDescricao() %></td>
    <td><%= m.getJustificativa() %></td>
    <td><%= m.getTipo() %></td>
    <td><%= m.getImpacto() %></td>
    <td><%= m.getUrgencia() %></td>
    <td><%= m.getDataSolicitacao() %></td>
</tr>
<%
        }
    } else {
%>
<tr><td colspan="7">Nenhuma mudança encontrada.</td></tr>
<%
    }
%>
    
    </table>
</body>
</html>
