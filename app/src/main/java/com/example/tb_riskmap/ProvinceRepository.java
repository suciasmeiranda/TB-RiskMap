package com.example.tb_riskmap;

import java.util.ArrayList;
import java.util.List;

public class ProvinceRepository {
    private static List<ProvinceData> cachedProvinces = null;

    public static List<ProvinceData> getAllProvinces() {
        if (cachedProvinces != null) return cachedProvinces;

        List<ProvinceData> list = new ArrayList<>();
        // Data based on 2024 CSV (Normalized 0.0 - 1.0)
        // Max values for normalization: Hospitals: 439, Puskesmas: 1106, Doctors: 26224, Nurses: 75462, Density: 16165, Sanitation: 96.83
        
        list.add(new ProvinceData("Aceh", 0.18, 0.33, 0.17, 0.30, 0.01, 0.84, 4.6951, 96.7494));
        list.add(new ProvinceData("Sumatera Utara", 0.48, 0.56, 0.36, 0.34, 0.01, 0.89, 2.1121, 99.1777));
        list.add(new ProvinceData("Sumatera Barat", 0.18, 0.25, 0.15, 0.17, 0.01, 0.75, -0.7392, 100.8000));
        list.add(new ProvinceData("Riau", 0.19, 0.22, 0.19, 0.17, 0.00, 0.89, 0.2933, 101.7068));
        list.add(new ProvinceData("Jambi", 0.10, 0.19, 0.08, 0.12, 0.00, 0.87, -1.6101, 103.6131));
        list.add(new ProvinceData("Sumatera Selatan", 0.20, 0.32, 0.18, 0.24, 0.01, 0.85, -3.3194, 104.9147));
        list.add(new ProvinceData("Bengkulu", 0.06, 0.16, 0.04, 0.07, 0.01, 0.86, -3.7928, 102.2608));
        list.add(new ProvinceData("Lampung", 0.19, 0.29, 0.13, 0.18, 0.02, 0.88, -4.5586, 105.4068));
        list.add(new ProvinceData("Kepulauan Bangka Belitung", 0.07, 0.06, 0.04, 0.05, 0.01, 0.97, -2.7410, 106.4406));
        list.add(new ProvinceData("Kepulauan Riau", 0.08, 0.09, 0.08, 0.07, 0.02, 0.94, 3.9456, 108.1429));
        list.add(new ProvinceData("DKI Jakarta", 0.43, 0.04, 0.76, 0.52, 1.00, 0.97, -6.2088, 106.8456));
        list.add(new ProvinceData("Jawa Barat", 0.98, 1.00, 1.00, 0.99, 0.08, 0.78, -6.9175, 107.6191));
        list.add(new ProvinceData("Jawa Tengah", 0.82, 0.80, 0.64, 0.89, 0.07, 0.90, -7.0623, 110.4203));
        list.add(new ProvinceData("DI Yogyakarta", 0.18, 0.11, 0.16, 0.15, 0.07, 1.00, -7.7956, 110.3695));
        list.add(new ProvinceData("Jawa Timur", 1.00, 0.88, 0.76, 1.00, 0.05, 0.88, -7.7337, 112.6326));
        list.add(new ProvinceData("Banten", 0.30, 0.23, 0.34, 0.25, 0.08, 0.91, -6.4058, 106.0600));
        list.add(new ProvinceData("Bali", 0.19, 0.11, 0.24, 0.18, 0.05, 1.00, -8.4095, 115.1889));
        list.add(new ProvinceData("Nusa Tenggara Barat", 0.10, 0.16, 0.08, 0.18, 0.02, 0.90, -8.6529, 117.3616));
        list.add(new ProvinceData("Nusa Tenggara Timur", 0.15, 0.39, 0.08, 0.22, 0.01, 0.80, -8.6574, 121.0794));
        list.add(new ProvinceData("Kalimantan Barat", 0.13, 0.23, 0.08, 0.16, 0.00, 0.84, -0.2789, 111.4753));
        list.add(new ProvinceData("Kalimantan Tengah", 0.08, 0.18, 0.06, 0.11, 0.00, 0.81, -1.6815, 113.3824));
        list.add(new ProvinceData("Kalimantan Selatan", 0.12, 0.22, 0.09, 0.14, 0.01, 0.86, -3.0926, 115.2838));
        list.add(new ProvinceData("Kalimantan Timur", 0.14, 0.17, 0.13, 0.16, 0.00, 0.95, 0.4112, 116.4760));
        list.add(new ProvinceData("Kalimantan Utara", 0.04, 0.05, 0.02, 0.04, 0.00, 0.88, 3.0731, 116.0414));
        list.add(new ProvinceData("Sulawesi Utara", 0.13, 0.18, 0.12, 0.14, 0.01, 0.90, 0.6247, 123.9750));
        list.add(new ProvinceData("Sulawesi Tengah", 0.13, 0.20, 0.06, 0.13, 0.00, 0.80, -1.4300, 121.4456));
        list.add(new ProvinceData("Sulawesi Selatan", 0.29, 0.43, 0.22, 0.39, 0.01, 0.97, -3.6688, 119.9741));
        list.add(new ProvinceData("Sulawesi Tenggara", 0.09, 0.28, 0.06, 0.15, 0.00, 0.94, -4.1449, 122.1746));
        list.add(new ProvinceData("Gorontalo", 0.05, 0.09, 0.02, 0.05, 0.01, 0.86, 0.6999, 122.4467));
        list.add(new ProvinceData("Sulawesi Barat", 0.04, 0.09, 0.02, 0.05, 0.01, 0.85, -2.8441, 119.2321));
        list.add(new ProvinceData("Maluku", 0.07, 0.22, 0.04, 0.10, 0.00, 0.83, -3.2385, 130.1453));
        list.add(new ProvinceData("Maluku Utara", 0.05, 0.14, 0.03, 0.06, 0.00, 0.85, 1.5700, 127.8000));
        list.add(new ProvinceData("Papua Barat", 0.03, 0.07, 0.02, 0.04, 0.00, 0.82, -1.3361, 133.1747));
        list.add(new ProvinceData("Papua Barat Daya", 0.03, 0.09, 0.01, 0.03, 0.00, 0.80, -0.87, 131.25));
        list.add(new ProvinceData("Papua", 0.04, 0.11, 0.03, 0.06, 0.00, 0.83, -4.2699, 138.0804));
        list.add(new ProvinceData("Papua Selatan", 0.02, 0.08, 0.01, 0.02, 0.00, 0.63, -8.49, 140.40));
        list.add(new ProvinceData("Papua Tengah", 0.03, 0.11, 0.02, 0.04, 0.00, 0.43, -3.36, 135.50));
        list.add(new ProvinceData("Papua Pegunungan", 0.02, 0.14, 0.01, 0.02, 0.00, 0.13, -4.09, 138.94));
        
        cachedProvinces = list;
        return list;
    }

    public static ProvinceData getHighestRiskProvince() {
        List<ProvinceData> provinces = getAllProvinces();
        ProvinceData highest = provinces.get(0);
        double maxScore = highest.getRiskScore();

        for (ProvinceData p : provinces) {
            double currentScore = p.getRiskScore();
            if (currentScore > maxScore) {
                maxScore = currentScore;
                highest = p;
            }
        }
        return highest;
    }
}
