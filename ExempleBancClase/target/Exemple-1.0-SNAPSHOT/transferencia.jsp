<%-- 
    Document   : transferencia
    Created on : 14 ene 2026, 19:03:57
    Author     : eric
--%>

<%@page import="com.mycompany.exemplebancclase.model.Account"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" crossorigin="anonymous">
    </head>
    <body>

        <nav class="navbar navbar-custom px-4 py-3 mb-4 d-flex justify-content-between align-items-center">
            <span class="fs-4">El Teu Banc Digital</span>
            <form action="Logout" method="POST">
                <a href="/logout" class="btn logout-btn btn-sm">Tancar Sessió</a>            </form>
        </nav>

        <%
            //recogemos la lista, si esa vacia damos mensaje de error, sino, mostramos el formulario
            List<Account> accounts = (List<Account>) request.getAttribute("accounts");
            if (accounts.isEmpty()) {
        %>
        <div id ="missatgeBuit" class="alert alert-info text-center">
            No tens cap compte per fer transferències, de moment. Torna enrere per a crear una.
        </div>
        <%
        } else {
        %>

        <!-- Formulario Transferencias -->
        <div class="form-transfer text-start">
            <h2 class="h4 mb-4 fw-bold text-center text-primary">Realizar Transferencia</h2>

            <!-- 1. SELECT DE CUENTAS DE ORIGEN -->
            <div class="mb-3">
                <label for="idCuentaOrigen" class="form-label fw-bold">
                    <i class="bi bi-wallet2"></i> Seleccione su Cuenta de Origen
                </label>
                <select class="form-select" id="origen">
                    <%
                        for (Account a : accounts) {
                    %>
                    <option value="<%= a.getId()%>">
                        IDAccount - <%= a.getId()%> | Name - <%= a.getName()%> | Money - <%= a.getBalance()%> - €
                    </option>
                    <%
                        }
                    %>
                </select>
            </div>

            <div class="d-grid">
                <button type="button" class="btn btn-outline-primary" id="idSeleccionarCuentaOrigen">
                    Selecciona Cuenta Origen
                </button>
            </div>

            <div id="contenidorDinamic" class="d-none mb-3">

            </div>
            <div class="d-grid gap-2">
                <button type="button" class="btn btn-success d-none" id="transfButton">
                    Fer Transferencia
                </button>
            </div>
            <div id="missatgeResultat" class="alert mt-3 d-none" ></div>
        </div>

        <%
            }
        %>


        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
        <script>
            $(document).ready(function () {
                $('#idSeleccionarCuentaOrigen').click(function () {
                    var origen = $('#origen').val();

                    $.ajax({
                        type: "POST",
                        url: 'ComptesPerTransferencia',
                        data: {origen: origen},
                        dataType: 'json',
                        success: function (llista) {
                            var $div = $("#contenidorDinamic");
                            // Nota: aquí deberías usar .removeClass("d-none") en lugar de .remove
                            $div.empty().removeClass("d-none");

                            var html = "<div class='mb-3'><label class='form-label text-secondary'>Destí: </label>";

                            // CORREGIDO: Comilla añadida después de form-select
                            html += '<select class="form-select" id="destí">';

                            $.each(llista, function (i, item) {
                                html += '<option value = "' + item.id + '">' + item.id + " " + item.name + '</option>';
                            });

                            html += '</select></div>';

                            // CORREGIDO: Comilla añadida después de class=
                            html += '<div class="mb-3"><label class="form-label text-secondary">IMPORT</label>';
                            html += '<input type="number" class="form-control" id="import" min="1" value="1"></div>';

                            $div.append(html);
                            $('#transfButton').removeClass('d-none');
                        },

                        error: function (xhr, status, error) {
                            console.error("Error en carregar dades: ", error);
                        }

                    });
                });
                 $('#transfButton').click(function () {
                // 1. Captura de valores
                var origen = $('#origen').val();
                var desti = $('#destí').val();
                var importe = $('#import').val();

                $.ajax({
                    type: "POST",
                    url: 'Transferencia',
                    data: {
                        origen: origen,
                        desti: desti,
                        importe: importe
                    },
                    dataType: 'json',
                    success: function (resposta) {
                        if (resposta.status === "OK") {
                            $('#missatgeResultat')
                                    .removeClass('d-none alert-danger')
                                    .addClass('alert-success')
                                    .text(resposta.meesage);
                        } else {
                            $('#missatgeResultat')
                                    .removeClass('d-none alert-success')
                                    .addClass('alert-danger')
                                    .text(resposta.missatge);
                        }
                    },
                    error: function (xhr, status, error) { // Inicio de error
                        console.error("Error en carregar dades: ", error);
                    }
                });
            });
            });

           
        </script>
    </body>
</html>