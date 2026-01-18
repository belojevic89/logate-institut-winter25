package com.logate.institut.winter25.enitity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "autor")
public class Autor {

    @Id
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "ime", length = 100)
    private String ime;

    @Column(name = "prezime", length = 100)
    private String prezime;

    @Column(name = "biografija", length = 1000)
    private String biografija;

//    @Column(name = "knjiga_id")
//    private Integer knjigaId;

    @ManyToMany(mappedBy = "autorSet", fetch = FetchType.EAGER)
    @JsonBackReference
    private Set<Knjiga> knjigaSet = new HashSet<>();
}