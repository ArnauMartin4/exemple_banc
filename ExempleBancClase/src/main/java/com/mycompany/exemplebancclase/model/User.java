
package com.mycompany.exemplebancclase.model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author mfontana
 */
public class User {
    private String nif;
    private String pass;
    private String name;
    private String surname;
    private List<Account> accounts;

    public User(String nif, String name, String surname) {
        this.nif = nif;
        this.name = name;
        this.surname = surname;
    }
    
    public User(String nif, String pass, String name, String surname) {
        this.nif = nif;
        this.pass = pass;
        this.name = name;
        this.surname = surname;
        accounts = new ArrayList<>();
    }

    public String getNif() {
        return nif;
    }

    public String getPass() {
        return pass;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public List<Account> getAccounts() {
        return accounts;
    }
    
    
}
