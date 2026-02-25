<%-- 
    Document   : welcome
    Created on : 12 dic 2025, 15:47:30
    Author     : mfontana
--%>

<%@page import="com.mycompany.exemplebancclase.model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>El Teu Banc Digital</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" crossorigin="anonymous">
        <style>
            .welcome-box {
                background-color: #cff4fc;
                border: 1px solid #b6effb;
                border-radius: 5px;
            }
            .card {
                height: 100%;
                border:black;
            }
        </style>
    </head>
    <body>
        <%
            User user = (User) session.getAttribute("usuari");
            String nombre = (user != null) ? user.getName() : "Usuari";
        %>

        <nav class="navbar navbar-dark bg-dark px-4">
            <span class="navbar-brand mb-0 h1">El Teu Banc Digital</span>
            <form action="Logout" method="POST" class="d-flex">
                <button class="btn btn-outline-secondary btn-sm text-light" type="submit">Tancar Sessió</button>
            </form>
        </nav>

        <div class="container mt-4">
            <div class="p-4 mb-4 welcome-box">
                <h4 class="alert-heading text-dark">Hola, <%= nombre %>!</h4>
                <p class="mb-0 text-secondary">Benvingut/da a la teva banca en línia. Què vols fer avui?</p>
            </div>

            <div class="row g-4 text-center">
                
                <div class="col-md-4">
                    <div class="card p-3 shadow-sm">
                        <div class="card-body d-flex flex-column justify-content-between">
                            <h5 class="card-title fw-bold text-secondary">Crear Compte</h5>
                            <p class="card-text text-muted">Obre una nova línia d'estalvi de forma immediata.</p>
                            <div>
                                <a href="createAccount.jsp" class="btn btn-primary px-4">Anar-hi</a>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="col-md-4">
                    <div class="card p-3 shadow-sm">
                        <div class="card-body d-flex flex-column justify-content-between">
                            <h5 class="card-title fw-bold text-secondary">Consultar Comptes</h5>
                            <p class="card-text text-muted">Revisa el teu saldo i l'estat dels teus comptes.</p>
                            <div>
                                <a href="watchAccounts" class="btn btn-primary px-4">Veure detalls</a>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="col-md-4">
                    <div class="card p-3 shadow-sm">
                        <div class="card-body d-flex flex-column justify-content-between">
                            <h5 class="card-title fw-bold text-secondary">Fer Transferencia</h5>
                            <p class="card-text text-muted">Envia diners a altres comptes de forma segura.</p>
                            <div>
                                <a href="ComptesTransferencia" class="btn btn-primary px-4">Transferir</a>
                            </div>
                        </div>
                    </div>
                </div>

            </div>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js" crossorigin="anonymous"></script>
    </body>
</html>