<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Cadastrar Risco</title></head>
<body>
    <h2>Novo Risco</h2>
    <form action="../risco" method="post">
        <label>ID da Mudança:</label><br/>
        <input type="number" name="mudancaId" required/><br/><br/>

        <label>Descrição do Risco:</label><br/>
        <input type="text" name="descricao" required/><br/><br/>

        <input type="submit" value="Cadastrar Risco"/>
    </form>
</body>
</html>
