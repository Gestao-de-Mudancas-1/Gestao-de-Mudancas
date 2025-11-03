<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Cadastrar Mitigação</title></head>
<body>
    <h2>Nova Medida de Mitigação</h2>
    <form action="../mitigacao" method="post">
        <label>ID do Risco:</label><br/>
        <input type="number" name="riscoId" required/><br/><br/>

        <label>Medida:</label><br/>
        <input type="text" name="medida" required/><br/><br/>

        <input type="submit" value="Cadastrar Mitigação"/>
    </form>
</body>
</html>
