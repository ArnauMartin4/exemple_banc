package com.mycompany.exemplebancclase.controller;

import com.google.gson.Gson;
import com.mycompany.exemplebancclase.dao.BankDAO;
import com.mycompany.exemplebancclase.exceptions.BankException;
import com.mycompany.exemplebancclase.model.AnswerTO;
import com.mycompany.exemplebancclase.model.User;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.regex.Pattern;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.Locale;
import java.util.ResourceBundle;

/**
 *
 * @author mfontana
 */
@WebServlet(name = "RegisterUser", urlPatterns = {"/RegisterUser"})
public class RegisterUser extends HttpServlet {

    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        //Cogemos el idioma del usuario de la sesión
        HttpSession session = request.getSession();
        Locale userLocale = (Locale) session.getAttribute("currentLocale");
        
        ResourceBundle traduccion = ResourceBundle.getBundle("com.mycompany.exemplebancclase.i18n.messages", userLocale);
        
        String nif = request.getParameter("nif");
        AnswerTO answer = new AnswerTO("", "");
        Gson gson = new Gson();
        try {
            if (!validateNif(nif)) {
                throw new BankException("message.nif.wrong");
            }
            String nom = request.getParameter("nom");
            String cognom = request.getParameter("cognom");
            String pass = request.getParameter("password");
            User u = new User(nif, pass, nom, cognom);
            BankDAO.getInstance().insertUser(u);
            answer.setStatus("OK");
            answer.setMessage(traduccion.getString("message.register"));
//            request.setAttribute("status", "OK");
//            request.setAttribute("message", "Usuari registrat.");
        } catch (BankException | SQLException | ClassNotFoundException ex) {
            answer.setStatus("ERROR");
            if(traduccion.containsKey(ex.getMessage())){
                answer.setMessage(traduccion.getString(ex.getMessage()));
            }
            else {
                answer.setMessage("Error inesperado: " + ex.getMessage());
            }
//            request.setAttribute("status", "ERROR");
//            request.setAttribute("message", ex.getMessage());
        }
//        request.getRequestDispatcher("/register.jsp").forward(request, response);
        String answerJson = gson.toJson(answer);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();
        out.print(answerJson);
        out.flush();
    }

    private boolean validateNif(String nif) {
        Pattern REGEXP = Pattern.compile("[0-9]{8}[A-Z]");
        String DIGITO_CONTROL = "TRWAGMYFPDXBNJZSQVHLCKE";
        String[] INVALIDOS = new String[]{"00000000T", "00000001R", "99999999R"};
        return Arrays.binarySearch(INVALIDOS, nif) < 0 // <1>
                && REGEXP.matcher(nif).matches() // <2>
                && nif.charAt(8) == DIGITO_CONTROL.charAt(Integer.parseInt(nif.substring(0, 8)) % 23);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Registra un usuari";
    }

}
