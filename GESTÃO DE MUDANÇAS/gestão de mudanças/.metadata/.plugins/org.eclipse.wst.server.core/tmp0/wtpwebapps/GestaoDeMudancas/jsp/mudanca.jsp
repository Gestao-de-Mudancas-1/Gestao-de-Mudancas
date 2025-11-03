
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
List<Mudanca> mudancas = (List<Mudanca>) request.getAttribute("mudancas");
<html>
<head>
    <title>Registrar Mudança</title>
</head>
<body>
    <h2>Nova Solicitação de Mudança</h2>
    <form action="../mudanca" method="post">
        <label>Descrição:</label><br/>
        <input type="text" name="descricao" required/><br/><br/>

        <label>Justificativa:</label><br/>
        <textarea name="justificativa" required></textarea><br/><br/>

        <label>Tipo:</label><br/>
        <input type="text" name="tipo" required/><br/><br/>

        <label>Impacto:</label><br/>
        <input type="text" name="impacto" required/><br/><br/>

        <label>Urgência:</label><br/>
        <input type="text" name="urgencia" required/><br/><br/>

        <input type="submit" value="Registrar Mudança"/>
    </form>
</body>
</html>
