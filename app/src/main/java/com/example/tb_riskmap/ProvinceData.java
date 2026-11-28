package com.example.tb_riskmap;

public class ProvinceData {
    private final String name;
    private final double hospitalPct;
    private final double puskesmasPct;
    private final double doctorPct;
    private final double nursePct;
    private final double densityPct;
    private final double sanitationPct;

    private final double lat;
    private final double lng;

    public ProvinceData(String name, double hospitalPct, double puskesmasPct, double doctorPct, double nursePct, double densityPct, double sanitationPct, double lat, double lng) {
        this.name = name;
        this.hospitalPct = hospitalPct;
        this.puskesmasPct = puskesmasPct;
        this.doctorPct = doctorPct;
        this.nursePct = nursePct;
        this.densityPct = densityPct;
        this.sanitationPct = sanitationPct;
        this.lat = lat;
        this.lng = lng;
    }

    public String getName() { return name; }
    public double getHospitalPct() { return hospitalPct; }
    public double getPuskesmasPct() { return puskesmasPct; }
    public double getDoctorPct() { return doctorPct; }
    public double getNursePct() { return nursePct; }
    public double getDensityPct() { return densityPct; }
    public double getSanitationPct() { return sanitationPct; }
    public double getLat() { return lat; }
    public double getLng() { return lng; }

    public double[] toInputArray() {
        return new double[]{hospitalPct, puskesmasPct, doctorPct, nursePct, densityPct, sanitationPct};
    }

    private Integer cachedRiskClass = null;
    private Double cachedScore = null;

    public int getRiskClass() {
        if (cachedRiskClass != null) return cachedRiskClass;
        
        double[] results = TBRiskModel.score(toInputArray());
        int bestClass = 0;
        double maxProb = results[0];
        for (int i = 1; i < results.length; i++) {
            if (results[i] > maxProb) {
                maxProb = results[i];
                bestClass = i;
            }
        }
        cachedRiskClass = bestClass;
        return bestClass;
    }

    public double getRiskScore() {
        if (cachedScore != null) return cachedScore;
        
        // Use the probability of "High Risk" from the ML Model for ranking
        double[] results = TBRiskModel.score(toInputArray());
        cachedScore = results[2]; // Index 2 is High Risk probability
        return cachedScore;
    }
}
