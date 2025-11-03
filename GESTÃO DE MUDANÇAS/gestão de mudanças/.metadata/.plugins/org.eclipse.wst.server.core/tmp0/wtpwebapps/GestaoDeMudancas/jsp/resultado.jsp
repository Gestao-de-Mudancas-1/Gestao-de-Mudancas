<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Registrar Resultado</title></head>
<body>
    <h2>Resultado da Mudança</h2>
    <form action="../resultado" method="post">
        <label>ID da Mudança:</label><br/>
        <input type="number" name="mudancaId" required/><br/><br/>

        <label>Sucesso (true/false):</label><br/>
        <input type="text" name="sucesso" required/><br/><br/>

        <label>Falhas:</label><br/>
        <textarea name="falhas"></textarea><br/><br/>

        <label>Efeitos Colaterais:</label><br/>
        <textarea name="efeitosColaterais"></textarea><br/><br/>

        <label>Recomendações:</label><br/>
        <textarea name="recomendacoes"></textarea><br/><br/>

        <input type="submit" value="Registrar Resultado"/>
    </form>
</body>
</html>
``