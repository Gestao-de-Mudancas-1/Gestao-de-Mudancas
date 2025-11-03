package controller;

import dao.EtapaDAO;
import model.Etapa;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@WebServlet("/etapa")
public class EtapaServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Etapa e = new Etapa();
        e.setMudancaId(Integer.parseInt(req.getParameter("mudancaId")));
        e.setDescricao(req.getParameter("descricao"));
        e.setDataPrevista(LocalDate.parse(req.getParameter("dataPrevista")));
        e.setStatus(req.getParameter("status"));

        new EtapaDAO().inserir(e);
        resp.sendRedirect("jsp/sucesso.jsp");
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int mudancaId = Integer.parseInt(req.getParameter("mudancaId"));
        List<Etapa> etapas = new EtapaDAO().listarPorMudanca(mudancaId);
        req.setAttribute("etapas", etapas);
        req.getRequestDispatcher("jsp/listaEtapas.jsp").forward(req, resp);
    }
}
