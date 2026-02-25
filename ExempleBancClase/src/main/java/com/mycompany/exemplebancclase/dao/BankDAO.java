package com.mycompany.exemplebancclase.dao;

import com.mycompany.exemplebancclase.exceptions.BankException;
import com.mycompany.exemplebancclase.model.Account;
import com.mycompany.exemplebancclase.model.User;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 *
 * @author mfontana
 */
public class BankDAO {

    private static BankDAO instance;

    private BankDAO() {
    }

    public static BankDAO getInstance() {
        if (instance == null) {
            instance = new BankDAO();
        }
        return instance;
    }
    public List<Account> selectAccountsWithoutOne(long id) throws SQLException, ClassNotFoundException {
        List<Account> comptes = new ArrayList<>();
        Connection c = conectar();
        String sql = "SELECT * FROM account WHERE idaccount != ?";
        
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int num = rs.getInt("idaccount");
                    String nom = rs.getString("name");
                    double saldo = rs.getDouble("balance");
                    comptes.add(new Account(num, nom, saldo));
                }
            }
        } finally {
            desconectar(c);
        }
        return comptes;
    }
    public List<Account> selectAccountByUserWithBalance (User u) throws SQLException, ClassNotFoundException{
        List<Account> comptes = new ArrayList();
        Connection c = conectar();
        try (Statement st = c.createStatement(); 
                ResultSet rs = st.executeQuery("select * FROM account where owner = ' " + u.getNif() + "' and balance > 0")) {
            while (rs.next()) {
                int num = rs.getInt("idaccount");
                String nom = rs.getString("name");
                double saldo = rs.getDouble("balance");
                comptes.add(new Account(num, nom, saldo));
            }
        }
        finally{
            desconectar(c);
        }
        return comptes;
    }

    public User login(String nif, String pass) throws SQLException, ClassNotFoundException, BankException {
        User u = null;
        Connection c = conectar();
        try (Statement st = c.createStatement()) {
            ResultSet rs = st.executeQuery("select * from user where nif = '" + nif + "' and pass = '" + pass + "';");
            if (rs.next()) {
                String name = rs.getString("name");
                String surname = rs.getString("surname");
                u = new User(nif, name, surname);
            } else {
                throw new BankException("Usuari o contrasenya incorrectes.");
            }
            rs.close();
        } finally {
            desconectar(c);
        }
        return u;
    }
    
    public void transfer(long origen, long destino, double importe) throws SQLException, ClassNotFoundException {
        Connection c = conectar();
        //Comprobar si tiene pasta el origen
        
        //Hacer una transacción para que si una de las dos consultas fallan no se siga haciendo
        c.setAutoCommit(false);
        try{
            PreparedStatement ps = c.prepareStatement("update account set balance = balance - ? where idaccount = ?;");
            ps.setDouble(1, importe);
            ps.setLong(2, origen);
            ps.executeUpdate();
            //Sumamos dinero al destino
            ps = c.prepareStatement("update account set balance = balance + ? where idaccount = ?;");
            ps.setDouble(1, importe);
            ps.setLong(2, origen);
            ps.executeUpdate();
            ps.close();
            c.commit();
        } catch (SQLException ex){
            c.rollback();
        } finally {
            c.setAutoCommit(true);
            desconectar(c);
        }

    }
    public void insertUser(User u) throws SQLException, ClassNotFoundException, BankException {
        if (existeUser(u.getNif())) {
            throw new BankException("Ja existeix un usuari amb el nif indicat.");
        }
        Connection c = conectar();
        try (PreparedStatement ps = c.prepareStatement("insert into user values (?, ?, ?, ?);")) {
            ps.setString(1, u.getNif());
            ps.setString(2, u.getPass());
            ps.setString(3, u.getName());
            ps.setString(4, u.getSurname());
            ps.executeUpdate();
        } finally {
            desconectar(c);
        }
    }

    private boolean existeUser(String nif) throws SQLException, ClassNotFoundException {
        Connection c = conectar();
        boolean existe;
        try (Statement st = c.createStatement(); ResultSet rs = st.executeQuery("select * from user where nif = '" + nif + "'")) {
            existe = rs.next();
        } finally {
            desconectar(c);
        }
        return existe;
    }
    
    public double selectSaldoById (long id) throws SQLException, ClassNotFoundException{
        Connection c = conectar();
        double saldo = 0;
        try(Statement st = c.createStatement(); ResultSet rs = st.executeQuery("select balance from account where idaccount = " + id + ";")){
            if (rs.next()){
                saldo = rs.getDouble("balance");
            }
        } finally {
            desconectar(c);
        }
        return saldo;
    }

    // conectar / desconectar
    private Connection conectar() throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.jdbc.Driver");
        String url = "jdbc:mysql://localhost:3306/calamot_bank";
        String user = "root";
        String pass = "root";
        Connection c = DriverManager.getConnection(url, user, pass);
        return c;
    }

    private void desconectar(Connection c) throws SQLException {
        c.close();
    }
}
