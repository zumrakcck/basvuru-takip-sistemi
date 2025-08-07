package com.basvurusistemi.test;

import java.sql.Connection;
import com.basvurusistemi.db.DBConnection;

public class TestConnection {
    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.connect();
            if (conn != null) {
                System.out.println("✅ Veritabanına başarıyla bağlanıldı.");
            } else {
                System.out.println("❌ Bağlantı başarısız.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("❌ Bağlantı sırasında hata oluştu.");
        }
    }
}

