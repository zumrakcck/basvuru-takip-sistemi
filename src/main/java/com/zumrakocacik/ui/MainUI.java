package com.zumrakocacik.ui;


import com.vaadin.annotations.Theme;
import com.vaadin.server.VaadinRequest;
import com.vaadin.ui.Label;
import com.vaadin.ui.UI;
import com.vaadin.ui.VerticalLayout;

@Theme("basvuru") // Tema klasörünün adıyla birebir aynı olmalı
public class MainUI extends UI {

    @Override
    protected void init(VaadinRequest vaadinRequest) {
        VerticalLayout layout = new VerticalLayout();
        layout.setMargin(true);
        layout.setSpacing(true);

        Label label = new Label("🎉 Başvuru Takip Sistemi Başarıyla Başladı!");
        layout.addComponent(label);

        setContent(layout);
    }
}
