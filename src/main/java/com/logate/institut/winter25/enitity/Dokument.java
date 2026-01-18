package com.logate.institut.winter25.enitity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "dokument")
public class Dokument {
    @Id
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "tip", length = 40)
    private String tip;

    @Column(name = "broj_dokumenta", length = 100)
    private String brojDokumenta;

    @OneToOne(mappedBy = "dokument")
    private Korisnik korisnik;
}