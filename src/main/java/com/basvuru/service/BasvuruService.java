package com.basvuru.service;

import com.basvuru.entity.Basvuru;
import com.basvuru.repository.BasvuruRepository;

import java.util.List;

public class BasvuruService {

    private BasvuruRepository repository = new BasvuruRepository();

    public void kaydet(Basvuru basvuru) {
        repository.save(basvuru);
    }

    public List<Basvuru> listele() {
        return repository.findAll();
    }

    public void guncelle(Basvuru basvuru) {
        repository.update(basvuru);
    }

    public void sil(long i) {
        repository.delete(i);
    }

    public Basvuru idIleGetir(Long id) {
        return repository.findById(id);
    }

    public void kapat() {
        repository.close();
    }
}
