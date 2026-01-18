package com.logate.institut.winter25.enitity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "role")
public class Role {
    @Id
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "kod", length = 100)
    private String kod;

    @Column(name = "opis", length = 1000)
    private String opis;

    @OneToMany(mappedBy = "role")
    private List<Korisnik> korisnikList = new ArrayList<>();

}