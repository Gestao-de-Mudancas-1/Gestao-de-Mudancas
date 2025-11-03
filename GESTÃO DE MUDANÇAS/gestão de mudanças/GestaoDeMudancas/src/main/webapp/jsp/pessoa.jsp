<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Cadastrar Pessoa</title></head>
<body>
    <h2>Nova Pessoa</h2>
    <form action="../pessoa" method="post">
        <label>Nome:</label><br/>
        <input type="text" name="nome" required/><br/><br/>

        <label>Cargo:</label><br/>
        <input type="text" name="cargo" required/><br/><br/>

        <label>Email:</label><br/>
        <input type="email" name="email" required/><br/><br/>

        <input type="submit" value="Cadastrar Pessoa"/>
    </form>
</body>
</html>
