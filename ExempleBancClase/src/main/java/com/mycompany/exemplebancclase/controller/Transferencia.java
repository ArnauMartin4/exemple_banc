/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.exemplebancclase.controller;

import com.google.gson.Gson;
import com.mycompany.exemplebancclase.dao.BankDAO;
import com.mycompany.exemplebancclase.exceptions.BankException;
import com.mycompany.exemplebancclase.model.AnswerTO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.SQLException;

/**
 *
 * @author eric
 */
@WebServlet(name = "Transferencia", urlPatterns = {"/Transferencia"})
public class Transferencia extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet Transferencia</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet Transferencia at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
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
        processRequest(request, response);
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
        long origen = Long.parseLong(request.getParameter("origen"));
        long desti = Long.parseLong(request.getParameter("desti"));
        double importe = Double.parseDouble(request.getParameter("importe"));
        Gson gson = new Gson();
        AnswerTO answer = new AnswerTO("","");
        try{
            double saldo = BankDAO.getInstance().selectSaldoById(origen);
            if (saldo < importe){
                throw new BankException("No tens suficient diners per a fer la transferència demanada");
            }
            BankDAO.getInstance().transfer(origen, desti, importe);
            answer.setStatus("OK");
            answer.setMessage("Transferencia realitzada.");
        } catch (SQLException | ClassNotFoundException | BankException ex){
            answer.setStatus("ERROR");
            answer.setMessage(ex.getMessage());
        }
        String answerJson = gson.toJson(answer);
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