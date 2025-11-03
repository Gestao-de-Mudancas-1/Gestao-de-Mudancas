package controller;

import dao.MitigacaoDAO;
import model.Mitigacao;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/mitigacao")
public class MitigacaoServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Mitigacao m = new Mitigacao();
        m.setRiscoId(Integer.parseInt(req.getParameter("riscoId")));
        m.setMedida(req.getParameter("medida"));

        new MitigacaoDAO().inserir(m);
        resp.sendRedirect("jsp/sucesso.jsp");
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int riscoId = Integer.parseInt(req.getParameter("riscoId"));
        List<Mitigacao> medidas = new MitigacaoDAO().listarPorRisco(riscoId);
        req.setAttribute("medidas", medidas);
        req.getRequestDispatcher("jsp/listaMitigacoes.jsp").forward(req, resp);
    }
}
