package com.example.tp4;

public class MeteoItem {

    private String date;
    private double tempMin;   // Celsius
    private double tempMax;   // Celsius
    private int    pression;
    private int    humidite;
    private String icone;

    // Conversion Kelvin → Celsius dans le constructeur
    public MeteoItem(String date, double minK, double maxK,
                     int pression, int humidite, String icone) {
        this.date      = date;
        this.tempMin = Math.round(minK * 10.0) / 10.0;
        this.tempMax   = Math.round(maxK * 10.0) / 10.0;
        this.pression  = pression;
        this.humidite  = humidite;
        this.icone     = icone;
    }

    public String getDate()     { return date; }
    public double getTempMin()  { return tempMin; }
    public double getTempMax()  { return tempMax; }
    public int    getPression() { return pression; }
    public int    getHumidite() { return humidite; }
    public String getIconUrl()  {
        return "https://openweathermap.org/img/w/" + icone + ".png";
    }
}
