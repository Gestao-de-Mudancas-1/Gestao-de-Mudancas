package controller;

import dao.ResultadoDAO;
import model.Resultado;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/resultado")
public class ResultadoServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Resultado r = new Resultado();
        r.setMudancaId(Integer.parseInt(req.getParameter("mudancaId")));
        r.setSucesso(Boolean.parseBoolean(req.getParameter("sucesso")));
        r.setFalhas(req.getParameter("falhas"));
        r.setEfeitosColaterais(req.getParameter("efeitosColaterais"));
        r.setRecomendacoes(req.getParameter("recomendacoes"));

        new ResultadoDAO().inserir(r);
        resp.sendRedirect("jsp/sucesso.jsp");
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int mudancaId = Integer.parseInt(req.getParameter("mudancaId"));
        Resultado resultado = new ResultadoDAO().buscarPorMudanca(mudancaId);
        req.setAttribute("resultado", resultado);
        req.getRequestDispatcher("jsp/resultadoDetalhe.jsp").forward(req, resp);
    }
}
