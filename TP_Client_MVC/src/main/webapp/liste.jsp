<%@ page import="java.util.*,model.Client" %>

<!DOCTYPE html>
<html>
<head>
    <title>Liste des Clients</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-5">

<h3>Liste des Clients</h3>

<!-- Bouton pour Ajouter un client -->
<div class="mt-3 mb-3">
    <a href="ajouter.jsp" class="btn btn-primary">
        + Ajouter un client
    </a>
</div>

<!-- Formulaire de recherche -->
<form class="row g-3" action="ClientServlet" method="get">
    <input type="hidden" name="action" value="search">

    <div class="col-auto">
        <input type="text" name="kw" class="form-control" placeholder="Rechercher...">
    </div>

    <div class="col-auto">
        <button class="btn btn-primary">Chercher</button>
    </div>
</form>

<!-- Tableau des clients -->
<table class="table table-striped mt-4">
    <thead>
        <tr>
            <th>ID</th>
            <th>Nom</th>
            <th>Prénom</th>
            <th>Âge</th>
            <th>Actions</th>
        </tr>
    </thead>

    <tbody>
    <%
        List<Client> clients = (List<Client>) request.getAttribute("clients");
        if (clients != null) {
            for (Client c : clients) {
    %>
        <tr>
            <td><%= c.getId() %></td>
            <td><%= c.getNom() %></td>
            <td><%= c.getPrenom() %></td>
            <td><%= c.getAge() %></td>
            <td>
                <a href="ClientServlet?action=edit&id=<%= c.getId() %>" 
                   class="btn btn-warning btn-sm">Modifier</a>

                <a href="ClientServlet?action=delete&id=<%= c.getId() %>" 
                   class="btn btn-danger btn-sm">Supprimer</a>
            </td>
        </tr>
    <% 
            } 
        } 
    %>
    </tbody>
</table>

</body>
</html>
