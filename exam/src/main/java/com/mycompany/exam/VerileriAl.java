package com.mycompany.exam;

import java.sql.*;
import java.util.*;

public class VerileriAl {

    public static List<Ders> dersleriCek(String bolum) throws SQLException {
        List<Ders> dersler = new ArrayList<>();
        try (Connection con = VeritabaniBaglantisi.baglan()) {
            String sql = "SELECT * FROM dersler WHERE bolum = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, bolum);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Ders d = new Ders(
                    rs.getString("ders_kodu"),
                    rs.getString("ders_adi"),
                    rs.getString("ogretim_elemani"),
                    rs.getString("bolum"),
                    rs.getString("sinif"),
                    rs.getInt("sinav_suresi")
                );
                dersler.add(d);
            }
        }
        return dersler;
    }

    public static List<Ogrenci> ogrencileriCek(String bolum) throws SQLException {
        List<Ogrenci> ogrenciler = new ArrayList<>();
        try (Connection con = VeritabaniBaglantisi.baglan()) {
            String sql = "SELECT * FROM ogrenci WHERE bolum = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, bolum);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Ogrenci o = new Ogrenci(
                    rs.getInt("id"),
                    rs.getString("ogr_no"),
                    rs.getString("ad_soyad"),
                    rs.getString("sinif"),
                    rs.getString("ders_kodu"),
                    rs.getString("bolum")
                );
                ogrenciler.add(o);
            }
        }
        return ogrenciler;
    }

    public static List<Derslik> derslikleriCek(String bolum) throws SQLException {
        List<Derslik> derslikler = new ArrayList<>();
        try (Connection con = VeritabaniBaglantisi.baglan()) {
            String sql = "SELECT * FROM derslik WHERE bolum_adi = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, bolum);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Derslik d = new Derslik(
                    rs.getInt("id"),
                    rs.getString("bolum_adi"),
                    rs.getString("derslik_kodu"),
                    rs.getString("derslik_adi"),
                    rs.getInt("kapasite"),
                    rs.getInt("enine_sira_sayisi"),
                    rs.getInt("boyuna_sira_sayisi"),
                    rs.getInt("sira_yapisi")
                );
                derslikler.add(d);
            }
        }
        return derslikler;
    }
}
