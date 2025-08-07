package com.basvuru.entity;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "basvurular")
public class Basvuru {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "basvuru_sahibi", nullable = false)
    private String basvuruSahibi;

    @Column(name = "basvuru_tarihi", nullable = false)
    private LocalDate basvuruTarihi;

    @Column(name = "basvuru_konusu", nullable = false)
    private String basvuruKonusu;

    @Column(name = "basvuru_aciklama", columnDefinition = "TEXT")
    private String basvuruAciklamasi;

    @Column(name = "olay_yeri_adresi")
    private String olayYeriAdresi;

    // Boş constructor (Hibernate için)
    public Basvuru() {}

    // Tüm alanları içeren constructor (isteğe bağlı)
    public Basvuru(String basvuruSahibi, LocalDate basvuruTarihi, String basvuruKonusu, String basvuruAciklamasi, String olayYeriAdresi) {
        this.basvuruSahibi = basvuruSahibi;
        this.basvuruTarihi = basvuruTarihi;
        this.basvuruKonusu = basvuruKonusu;
        this.basvuruAciklamasi = basvuruAciklamasi;
        this.olayYeriAdresi = olayYeriAdresi;
    }

    // Getter ve Setter metodları

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBasvuruSahibi() {
        return basvuruSahibi;
    }

    public void setBasvuruSahibi(String basvuruSahibi) {
        this.basvuruSahibi = basvuruSahibi;
    }

    public LocalDate getBasvuruTarihi() {
        return basvuruTarihi;
    }

    public void setBasvuruTarihi(LocalDate basvuruTarihi) {
        this.basvuruTarihi = basvuruTarihi;
    }

    public String getBasvuruKonusu() {
        return basvuruKonusu;
    }

    public void setBasvuruKonusu(String basvuruKonusu) {
        this.basvuruKonusu = basvuruKonusu;
    }

    public String getBasvuruAciklamasi() {
        return basvuruAciklamasi;
    }

    public void setBasvuruAciklamasi(String basvuruAciklamasi) {
        this.basvuruAciklamasi = basvuruAciklamasi;
    }

    public String getOlayYeriAdresi() {
        return olayYeriAdresi;
    }

    public void setOlayYeriAdresi(String olayYeriAdresi) {
        this.olayYeriAdresi = olayYeriAdresi;
    }

    @Override
    public String toString() {
        return "Basvuru{" +
                "id=" + id +
                ", basvuruSahibi='" + basvuruSahibi + '\'' +
                ", basvuruTarihi=" + basvuruTarihi +
                ", basvuruKonusu='" + basvuruKonusu + '\'' +
                ", basvuruAciklamasi='" + basvuruAciklamasi + '\'' +
                ", olayYeriAdresi='" + olayYeriAdresi + '\'' +
                '}';
    }
}
