package edu.escuelaing.arep.lamda;

public class User {

    private String username;
    private String password;

    public User() {
    }

    public String getName() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setUsername(String username) {
        this.username = username;
    }

}
