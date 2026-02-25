<%-- 
    Document   : login
    Created on : 12 dic 2025, 15:15:57
    Author     : mfontana
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" crossorigin="anonymous">
    </head>
    <body>
        <div class="container">
            <!-- Fila per centrar el contingut -->
            <div class="row justify-content-center">
                <!-- Columna que limita l'amplada del formulari:
                     - col-12: Amplada completa en mòbils (xs)
                     - col-md-6: Ocupa 6 de 12 columnes (50%) en tauletes (md) i superiors
                     - col-lg-4: Ocupa 4 de 12 columnes (33%) en ordinadors (lg) i superiors
                -->
                <div class="col-12 col-md-6 col-lg-4">

                    <div class="container mt-5 p-4 bg-white rounded shadow">
                        <header class="text-center mb-4">
                            <h2 class="text-primary">Login a Calamot Bank</h2>
                        </header>

                        <form id="loginForm" method="POST" action="Login">
                            <!-- Camps del formulari... -->
                            <div class="mb-3">
                                <label for="nif" class="form-label">NIF: </label>
                                <input type="text" class="form-control" id="nif" name="nif" 
                                       required minlength="9" maxlength="9">
                                <div id="nifFeedback" class="form-text"></div>
                            </div>
                            <div class="mb-3">
                                <label for="password" class="form-label">Contrasenya (Màx. 10 caracters)</label>
                                <input type="password" class="form-control" id="password" name="password" 
                                       required minlength="4" maxlength="10">
                            </div>
                            <div class="d-grid gap-2 mt-4">
                                <button type="submit" class="btn btn-primary" id="btnRegistro">
                                    Login
                                </button>
                            </div>
                        </form>
                        <%
                            String message = (String) request.getAttribute("message");
                            if (message != null) {
                        %>
                        <div class="alert alert-danger" role="alert">
                            <%= message%>
                        </div>
                        <%
                            }
                        %>
                    </div>
                </div>
            </div>
        </div>
    </body>
</html>
