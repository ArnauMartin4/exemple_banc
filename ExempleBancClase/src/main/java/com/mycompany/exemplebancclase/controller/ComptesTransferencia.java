/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.exemplebancclase.controller;

import com.google.gson.Gson;
import com.mycompany.exemplebancclase.dao.BankDAO;
import com.mycompany.exemplebancclase.model.Account;
import com.mycompany.exemplebancclase.model.User;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author eric
 */
@WebServlet(name = "ComptesTransferencia", urlPatterns = {"/ComptesTransferencia"})
public class ComptesTransferencia extends HttpServlet {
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
        HttpSession  session = request.getSession();
        User u = (User) session.getAttribute("usuari");
        List<Account> accounts;
        if (u != null) {
            try {
                accounts = BankDAO.getInstance().selectAccountByUserWithBalance(u);
                request.setAttribute("accounts", accounts);
            } catch (SQLException | ClassNotFoundException ex) {
                Logger.getLogger(ComptesTransferencia.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        request.getRequestDispatcher("/transferencia.jsp").forward(request, response);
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
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        long idAccount = Long.parseLong(request.getParameter("origen"));
        Gson gson = new Gson();
        String answerJson = "";
        try {
            List<Account> accounts = BankDAO.getInstance().selectAccountsWithoutOne(idAccount);
            answerJson = gson.toJson(accounts);
        } catch (SQLException | ClassNotFoundException ex) {
            Logger.getLogger(ComptesTransferencia.class.getName()).log(Level.SEVERE, null, ex);
        }
       
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();
        out.print(answerJson);
        out.flush();
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
