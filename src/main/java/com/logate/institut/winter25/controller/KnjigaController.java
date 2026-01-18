package com.logate.institut.winter25.controller;

import com.logate.institut.winter25.enitity.Knjiga;
import com.logate.institut.winter25.service.KnjigaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/knjiga")
@RequiredArgsConstructor
public class KnjigaController {

    private final KnjigaService knjigaService;

    @GetMapping
    ResponseEntity<List<Knjiga>> getAll() {
        List<Knjiga> response = knjigaService.getAll();
        return null;
    }
}
