package com.logate.institut.winter25.enitity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@ToString
@Entity
@Table(name = "knjiga")
public class Knjiga {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "naslov")
    private String naslov;

    @Column(name = "broj_strana")
    private Integer brStrana;

    @Column(name = "datum_izdavanja")
    private LocalDate datumIzdavanja;

    @Column(name = "ISBN")
    private String isbn;

    @Column(name = "ukupno_primjeraka")
    private Integer ukPrimjeraka;

    @Column(name = "sinopsis")
    private String description;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "knjiga_autor",
                joinColumns = @JoinColumn(name = "knjiga_id", referencedColumnName = "id"),
                inverseJoinColumns = @JoinColumn(name = "autor_id", referencedColumnName = "id")
    )
    @JsonManagedReference
    private Set<Autor> autorSet = new HashSet<>();

}
