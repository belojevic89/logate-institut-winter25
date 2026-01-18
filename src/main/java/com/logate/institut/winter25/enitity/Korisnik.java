package com.logate.institut.winter25.enitity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "korisnik")
public class Korisnik {
    @Id
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "ime", length = 100)
    private String ime;

    @Column(name = "prezime", length = 100)
    private String prezime;

    @Column(name = "username", length = 20)
    private String username;

    @Column(name = "email", length = 100)
    private String email;

    @Column(name = "password", length = 100)
    private String password;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @OneToOne
    @JoinColumn(name = "dokument_id")
    private Dokument dokument;

    @ManyToOne
    @JoinColumn(name = "role_id")
    private Role role;
}