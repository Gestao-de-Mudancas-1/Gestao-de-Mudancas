package controller;

import dao.MudancaDAO;
import model.Mudanca;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@WebServlet("/mudanca")
public class MudancaServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Mudanca m = new Mudanca();
        m.setDescricao(req.getParameter("descricao"));
        m.setJustificativa(req.getParameter("justificativa"));
        m.setTipo(req.getParameter("tipo"));
        m.setImpacto(req.getParameter("impacto"));
        m.setUrgencia(req.getParameter("urgencia"));
        m.setDataSolicitacao(LocalDate.now());

        new MudancaDAO().inserir(m);
        resp.sendRedirect("jsp/sucesso.jsp");
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        MudancaDAO dao = new MudancaDAO();
        List<Mudanca> mudancas = dao.listarTodas();

        req.setAttribute("mudancas", mudancas);
        RequestDispatcher rd = req.getRequestDispatcher("jsp/listaMudancas.jsp");
        rd.forward(req, resp);
    }

}
