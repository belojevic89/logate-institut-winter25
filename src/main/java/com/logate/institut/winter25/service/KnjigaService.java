package com.logate.institut.winter25.service;

import com.logate.institut.winter25.enitity.Knjiga;
import com.logate.institut.winter25.repository.KnjigaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KnjigaService {

    private final KnjigaRepository knjigaRepository;

    public List<Knjiga> getAll() {
        return knjigaRepository.findAll();
    }
}
