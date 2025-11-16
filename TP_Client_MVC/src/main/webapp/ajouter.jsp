<!DOCTYPE html>
<html>
<head>
    <title>Ajouter Client</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="container mt-5">
<h3>Ajouter un client</h3>

<form action="ClientServlet?action=add" method="post">

    <div class="mb-3">
        <label>Nom</label>
        <input class="form-control" name="nom">
    </div>

    <div class="mb-3">
        <label>Prénom</label>
        <input class="form-control" name="prenom">
    </div>

    <div class="mb-3">
        <label>Âge</label>
        <input type="number" class="form-control" name="age">
    </div>

    <button class="btn btn-primary">Ajouter</button>
</form>

</body>
</html>
