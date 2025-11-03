package controller;

import dao.RiscoDAO;
import model.Risco;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/risco")
public class RiscoServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Risco r = new Risco();
        r.setMudancaId(Integer.parseInt(req.getParameter("mudancaId")));
        r.setDescricao(req.getParameter("descricao"));

        new RiscoDAO().inserir(r);
        resp.sendRedirect("jsp/sucesso.jsp");
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int mudancaId = Integer.parseInt(req.getParameter("mudancaId"));
        List<Risco> riscos = new RiscoDAO().listarPorMudanca(mudancaId);
        req.setAttribute("riscos", riscos);
        req.getRequestDispatcher("jsp/listaRiscos.jsp").forward(req, resp);
    }
}
