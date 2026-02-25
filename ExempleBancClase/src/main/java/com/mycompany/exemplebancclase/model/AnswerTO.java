
package com.mycompany.exemplebancclase.model;

/**
 *
 * @author mfontana
 */
public class AnswerTO {
    private String status;
    private String message;

    public AnswerTO(String status, String message) {
        this.status = status;
        this.message = message;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
    
    
    
}
