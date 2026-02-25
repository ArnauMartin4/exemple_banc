<%-- 
    Document   : register
    Created on : 11 dic 2025, 15:47:17
    Author     : mfontana
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title><fmt:message key="title.register"/></title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" crossorigin="anonymous">
    </head>
    <body>
        <div class="d-flex justify-content-end p-2 gap-2">
            <!-- Enllaç per al Català -->
            <!-- 1. Canviem href a 'ca' (sense _ES) -->
            <a href="?lang=ca"
               title="Canviar a Català" 
               class="btn btn-sm d-flex align-items-center ${sessionScope.currentLocale.language == 'ca' ? 'btn-primary' : 'btn-outline-secondary opacity-75'}">
                <i class="bi bi-translate me-1"></i> CA
            </a>

            <!-- Enllaç per al Castellà -->
            <a href="?lang=es" 
               title="Cambiar a Español" 
               class="btn btn-sm d-flex align-items-center ${sessionScope.currentLocale.language == 'es' ? 'btn-primary' : 'btn-outline-secondary opacity-75'}">
                <i class="bi bi-translate me-1"></i> ES
            </a>
        </div>
        <div class="container mt-5 p-4 bg-white rounded shadow">
            <header class="text-center mb-4">
                <h2 class="text-primary"><fmt:message key="h2.register"/></h2>
                <p class="text-muted">Crea el teu compte</p>
            </header>

            <div class="mb-3">
                <label for="nif" class="form-label">NIF: </label>
                <input type="text" class="form-control" id="nif" name="nif" 
                       required minlength="9" maxlength="9">
                <div id="nifFeedback" class="form-text"></div>
            </div>
            <div class="mb-3">
                <label for="nom" class="form-label">Nom: (Màx. 20 caracters)</label>
                <input type="text" class="form-control" id="nom" name="nom" 
                       required maxlength="20">
            </div>
            <div class="mb-3">
                <label for="cognom" class="form-label">Cognoms: (Màx. 50 caracters)</label>
                <input type="text" class="form-control" id="cognom" name="cognom" 
                       required maxlength="20">
            </div>
            <div class="mb-3">
                <label for="password" class="form-label">Contrasenya (Màx. 10 caracters)</label>
                <input type="password" class="form-control" id="password" name="password" 
                       required minlength="4" maxlength="10">
            </div>
            <div class="d-grid gap-2 mt-4">
                <button type="submit" class="btn btn-primary" id="btnRegistro">
                    Registrar-se
                </button>
            </div>

            <div id="resposta"></div>
        </div>
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
        <script>
            $(document).ready(function() {
                // función que se ejecutará cuando se haga click en el botón
                $('#btnRegistro').click(function() {
                    // recogemos valores del formulario
                    var nif = $('#nif').val();
                    var nom = $('#nom').val();
                    var cognom = $('#cognom').val();
                    var password = $('#password').val();
                    
                    $.ajax({
                        type: 'POST',
                        data: {nif: nif, nom: nom, cognom: cognom, password: password},
                        dataType: "json",
                        url: 'RegisterUser',
                        success: function(result){
                            $('#resposta').text(result.message);
                            if (result.status === "OK") {
                                $('#resposta').css('color', 'green');
                            } else {
                                $('#resposta').css('color', 'red');
                            }
                            
                        },
                        error: function(jqXHR, textStatus, errorThrown){
                            // error
                            console.log(textStatus);
                        }
                        
                    });
                });
            });
        </script>
    </body>
</html>
