package controller;

import dao.PessoaDAO;
import model.Pessoa;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/pessoa")
public class PessoaServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Pessoa p = new Pessoa();
        p.setNome(req.getParameter("nome"));
        p.setCargo(req.getParameter("cargo"));
        p.setEmail(req.getParameter("email"));

        new PessoaDAO().inserir(p);
        resp.sendRedirect("jsp/sucesso.jsp");
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Pessoa> pessoas = new PessoaDAO().listarTodas();
        req.setAttribute("pessoas", pessoas);
        req.getRequestDispatcher("jsp/listaPessoas.jsp").forward(req, resp);
    }
}
