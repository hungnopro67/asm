package com.example.ASM.model;

import java.io.Serializable;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@SuppressWarnings("serial")
@Data
@Entity 
@Table(name = "Accounts")
public class Account implements Serializable {
    @Id
    private String username;
    private String password;
    private String fullname;
    private String email;
    private String photo;

    @JsonIgnore
    @OneToMany(mappedBy = "account", fetch = FetchType.EAGER) // Khớp với Authority.account
    List<Authority> authorities;

    @JsonIgnore
    @OneToMany(mappedBy = "account") // Khớp với Order.account
    List<Order> orders;

    // Getter viết tay để UserService không bị đỏ
    public String getPassword() { return password; }
    public List<Authority> getAuthorities() { return authorities; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public void setPassword(String password) { this.password = password; }

    public String getFullname() { return fullname; }
    public void setFullname(String fullname) { this.fullname = fullname; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoto() { return photo; }
    public void setPhoto(String photo) { this.photo = photo; }
    
    public void setAuthorities(List<Authority> authorities) { this.authorities = authorities; }
}