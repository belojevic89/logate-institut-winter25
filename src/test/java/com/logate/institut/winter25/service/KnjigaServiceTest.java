package com.logate.institut.winter25.service;

import com.logate.institut.winter25.enitity.Knjiga;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;


import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
class KnjigaServiceTest {

    @Autowired
    private KnjigaService knjigaService;

    @Test
    public void vracanjeSvihKnjiga() {
        List<Knjiga> knjigaList = knjigaService.getAll();
        for(Knjiga knjiga : knjigaList) {
            log.info("Knjiga je: {}", knjiga.toString());
        }
    }
}