package models;

import enums.Role;

import java.util.ArrayList;
import java.util.List;

public class Users {
    private int id;
    private String userName;
    private  String email;
    private String password;
    private Role role;

    public Users(int id, String userName, String email, String password, Role role) {
        this.id = 1000;
        this.userName = userName;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public static List<Users> usersList = new ArrayList<>();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "Users{" +
                "userName='" + userName + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", role=" + role +
                '}';
    }
}
