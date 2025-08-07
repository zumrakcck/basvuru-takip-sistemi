package com.zumrakocacik.ui;

import com.basvuru.entity.Basvuru;
import com.basvuru.repository.BasvuruRepository;
import com.vaadin.annotations.Theme;
import com.vaadin.annotations.VaadinServletConfiguration;
import com.vaadin.server.VaadinRequest;
import com.vaadin.server.VaadinServlet;
import com.vaadin.ui.*;

import javax.servlet.annotation.WebServlet;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;


@Theme("basvuru")
public class MainView extends UI {

    private TextField txtSahip = new TextField("Başvuru Sahibi");
    private DateField txtTarih = new DateField("Başvuru Tarihi");
    private TextField txtKonu = new TextField("Başvuru Konusu");
    private TextField txtAdres = new TextField("Olay Yeri Adresi");
    private TextArea txtAciklama = new TextArea("Başvuru Açıklaması");

    private Button btnEkle = new Button("Ekle");
    private Button btnGuncelle = new Button("Güncelle");
    private Button btnSil = new Button("Sil");
    private TextField txtAra = new TextField("Ara");
    private Button btnAra = new Button("Ara");

    private Grid<Basvuru> grid = new Grid<>();
    private BasvuruRepository repo = new BasvuruRepository();
    private Basvuru seciliBasvuru = null;

    @WebServlet(urlPatterns = "/*", name = "MainUIServlet", asyncSupported = true)
    @VaadinServletConfiguration(ui = MainView.class, productionMode = false)
    public static class MainUIServlet extends VaadinServlet {}

    @Override
    protected void init(VaadinRequest request) {
        VerticalLayout layout = new VerticalLayout();
        layout.setMargin(true);
        layout.setSpacing(true);

        // Başlık
        Label title = new Label("Başvuru Takip Sistemi");
        title.setStyleName("h1");
        HorizontalLayout titleLayout = new HorizontalLayout(title);
        titleLayout.setWidth("100%");
        titleLayout.setComponentAlignment(title, Alignment.MIDDLE_CENTER);

        // Butonlar
        btnEkle.setWidth("130px");
        btnGuncelle.setWidth("130px");
        btnSil.setWidth("130px");
        btnAra.setWidth("130px");
        
        // Form
        GridLayout formLayout = new GridLayout(2, 3);
        formLayout.setSpacing(true);
        formLayout.setMargin(true);
        formLayout.setWidth("100%");

        txtSahip.setWidth("100%");
        txtTarih.setWidth("100%");
        txtKonu.setWidth("100%");
        txtAdres.setWidth("100%");
        txtAciklama.setWidth("100%");
        txtAciklama.setHeight("100px");

        formLayout.addComponent(txtSahip, 0, 0);
        formLayout.addComponent(txtTarih, 1, 0);
        formLayout.addComponent(txtKonu, 0, 1);
        formLayout.addComponent(txtAdres, 1, 1);
        formLayout.addComponent(txtAciklama, 0, 2, 1, 2);

        // Butonlar
        HorizontalLayout buttons = new HorizontalLayout(btnEkle, btnGuncelle, btnSil);
        buttons.setSpacing(true);

        // Arama
        txtAra.setWidth("300px");
        btnAra.setWidth("120px");
        btnAra.setHeight("40px");
        txtAra.setHeight("40px");

        HorizontalLayout searchLayout = new HorizontalLayout(txtAra, btnAra);
        searchLayout.setSpacing(true);
        searchLayout.setDefaultComponentAlignment(Alignment.MIDDLE_LEFT);


        btnEkle.addStyleName("my-button");
        btnGuncelle.addStyleName("my-button");
        btnSil.addStyleName("my-button");
        btnAra.addStyleName("my-button");


        // Grid Ayarları
        grid.removeAllColumns();
        grid.addColumn(Basvuru::getId).setCaption("ID");
        grid.addColumn(Basvuru::getBasvuruSahibi).setCaption("Başvuru Sahibi");
        grid.addColumn(Basvuru::getBasvuruTarihi).setCaption("Tarih");
        grid.addColumn(Basvuru::getBasvuruKonusu).setCaption("Konu");
        grid.addColumn(Basvuru::getBasvuruAciklamasi).setCaption("Açıklama");
        grid.addColumn(Basvuru::getOlayYeriAdresi).setCaption("Adres");

        grid.setSizeFull();
        grid.setSelectionMode(Grid.SelectionMode.SINGLE);

        // Grid seçim olayı
        grid.addSelectionListener(event -> {
            seciliBasvuru = event.getFirstSelectedItem().orElse(null);
            if (seciliBasvuru != null) {
                txtSahip.setValue(nonNullOrEmpty(seciliBasvuru.getBasvuruSahibi()));
                txtTarih.setValue(seciliBasvuru.getBasvuruTarihi() != null ? seciliBasvuru.getBasvuruTarihi() : LocalDate.now());
                txtKonu.setValue(nonNullOrEmpty(seciliBasvuru.getBasvuruKonusu()));
                txtAdres.setValue(nonNullOrEmpty(seciliBasvuru.getOlayYeriAdresi()));
                txtAciklama.setValue(nonNullOrEmpty(seciliBasvuru.getBasvuruAciklamasi()));
            }
        });

        // İlk verileri yükle
        grid.setItems(repo.findAll());

        // Ekle Butonu
        btnEkle.addClickListener(e -> {
            Basvuru basvuru = new Basvuru();
            basvuru.setBasvuruSahibi(txtSahip.getValue());
            basvuru.setBasvuruTarihi(txtTarih.getValue() != null ? txtTarih.getValue() : LocalDate.now());
            basvuru.setBasvuruKonusu(txtKonu.getValue());
            basvuru.setOlayYeriAdresi(txtAdres.getValue());
            basvuru.setBasvuruAciklamasi(txtAciklama.getValue());

            repo.save(basvuru);
            grid.setItems(repo.findAll());
            clearForm();
        });

        // Güncelle Butonu
        btnGuncelle.addClickListener(e -> {
            if (seciliBasvuru != null) {
                seciliBasvuru.setBasvuruSahibi(txtSahip.getValue());
                seciliBasvuru.setBasvuruTarihi(txtTarih.getValue());
                seciliBasvuru.setBasvuruKonusu(txtKonu.getValue());
                seciliBasvuru.setOlayYeriAdresi(txtAdres.getValue());
                seciliBasvuru.setBasvuruAciklamasi(txtAciklama.getValue());

                repo.update(seciliBasvuru);
                grid.setItems(repo.findAll());
                clearForm();
            }
        });

        // Sil Butonu
        btnSil.addClickListener(e -> {
            if (seciliBasvuru != null) {
                repo.delete(seciliBasvuru.getId());
                grid.setItems(repo.findAll());
                clearForm();
            }
        });

        // Ara Butonu
        btnAra.addClickListener(e -> {
            String kelime = txtAra.getValue() != null ? txtAra.getValue().toLowerCase() : "";
            List<Basvuru> filtrelenmis = repo.findAll().stream()
                .filter(b ->
                    (b.getBasvuruSahibi() != null && b.getBasvuruSahibi().toLowerCase().contains(kelime)) ||
                    (b.getBasvuruKonusu() != null && b.getBasvuruKonusu().toLowerCase().contains(kelime)) ||
                    (b.getBasvuruAciklamasi() != null && b.getBasvuruAciklamasi().toLowerCase().contains(kelime)) ||
                    (b.getOlayYeriAdresi() != null && b.getOlayYeriAdresi().toLowerCase().contains(kelime))
                )
                .collect(Collectors.toList());

            grid.setItems(filtrelenmis);
        });

        // Layout'a ekle
        layout.addComponents(titleLayout, formLayout, buttons, searchLayout, grid);
        setContent(layout);
    }

    private void clearForm() {
        txtSahip.clear();
        txtTarih.clear();
        txtKonu.clear();
        txtAdres.clear();
        txtAciklama.clear();
        seciliBasvuru = null;
    }

    private String nonNullOrEmpty(String s) {
        return s == null ? "" : s;
    }
}

