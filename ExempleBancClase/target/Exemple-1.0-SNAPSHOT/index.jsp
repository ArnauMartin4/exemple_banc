<%-- 
    Document   : index
    Created on : 23 ene 2026, 16:10:28
    Author     : eric
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Calamot Bank</title>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" crossorigin="anonymous">
    </head>
    <body>
        <div class="container text-center">
            <h1>Calamot Bank</h1>
            <p class="lead mb-5">La vostra plataforma financera segura i ràpida.</p>

            <div class="d-grid gap-3 d-sm-block">
                <!-- Botó de Registre (Acció Primària) -->
                <a href="register.jsp" class="btn btn-primary btn-lg px-4 me-sm-3">
                    Registre
                </a>

                <!-- Botó d'Iniciar Sessió (Acció Secundària) -->
                <a href="login.jsp" class="btn btn-secondary btn-lg px-4">
                    Iniciar Sessió
                </a>
            </div>
        </div>

        <!-- Inclou Bootstrap JS (al final del body, tal com es recomana) -->
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script> 
    </body>
</html>
