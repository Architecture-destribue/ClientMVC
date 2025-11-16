package web;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

import metier.*;
import model.Client;

public class ClientServlet extends HttpServlet {

    IClientMetier metier = new ClientMetierImpl();

    protected void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if (action == null || action.equals("list")) {
            listClients(req, resp);
        }

        else if (action.equals("add")) {
            addClient(req, resp);
        }

        else if (action.equals("delete")) {
            deleteClient(req, resp);
        }

        else if (action.equals("edit")) {
            showEditForm(req, resp);
        }

        else if (action.equals("update")) {
            updateClient(req, resp);
        }

        else if (action.equals("search")) {
            searchClient(req, resp);
        }
    }

    private void listClients(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("clients", metier.getAllClients());
        req.getRequestDispatcher("liste.jsp").forward(req, resp);
    }

    private void addClient(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        String nom = req.getParameter("nom");
        String prenom = req.getParameter("prenom");
        int age = Integer.parseInt(req.getParameter("age"));

        metier.addClient(new Client(nom, prenom, age));

        resp.sendRedirect("ClientServlet?action=list");
    }

    private void deleteClient(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        metier.deleteClient(id);
        resp.sendRedirect("ClientServlet?action=list");
    }

    private void showEditForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Client c = metier.getClient(id);
        req.setAttribute("client", c);
        req.getRequestDispatcher("edit.jsp").forward(req, resp);
    }

    private void updateClient(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        String nom = req.getParameter("nom");
        String prenom = req.getParameter("prenom");
        int age = Integer.parseInt(req.getParameter("age"));

        metier.updateClient(new Client(id, nom, prenom, age));

        resp.sendRedirect("ClientServlet?action=list");
    }

    private void searchClient(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String kw = req.getParameter("kw");
        req.setAttribute("clients", metier.searchClients(kw));
        req.getRequestDispatcher("liste.jsp").forward(req, resp);
    }
}
