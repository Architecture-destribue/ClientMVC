<%@ page import="model.Client" %>
<%
    Client c = (Client) request.getAttribute("client");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Modifier Client</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="container mt-5">

<h3>Modifier le client</h3>

<form action="ClientServlet?action=update" method="post">

    <input type="hidden" name="id" value="<%= c.getId() %>">

    <div class="mb-3">
        <label>Nom</label>
        <input class="form-control" name="nom" value="<%= c.getNom() %>">
    </div>

    <div class="mb-3">
        <label>Prénom</label>
        <input class="form-control" name="prenom" value="<%= c.getPrenom() %>">
    </div>

    <div class="mb-3">
        <label>Age</label>
        <input type="number" class="form-control" name="age" value="<%= c.getAge() %>">
    </div>

    <button class="btn btn-primary">Modifier</button>
</form>

</body>
</html>
