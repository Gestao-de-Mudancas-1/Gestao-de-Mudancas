<%@page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Adicionar Etapa</title></head>
<body>
    <h2>Nova Etapa</h2>
    <form action="../etapa" method="post">
        <label>ID da Mudança:</label><br/>
        <input type="number" name="mudancaId" required/><br/><br/>

        <label>Descrição:</label><br/>
        <input type="text" name="descricao" required/><br/><br/>

        <label>Data Prevista (AAAA-MM-DD):</label><br/>
        <input type="text" name="dataPrevista" required/><br/><br/>

        <label>Status:</label><br/>
        <input type="text" name="status" required/><br/><br/>

        <input type="submit" value="Adicionar Etapa"/>
    </form>
</body>
</html>
