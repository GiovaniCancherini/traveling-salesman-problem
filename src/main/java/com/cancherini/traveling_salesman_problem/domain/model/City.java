package com.cancherini.traveling_salesman_problem.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class City {
    private Double latitude, longitude; 
    private String cityName;

    public double getDistanceTo(City outra) {
        double latitudeStart = this.latitude;
        double longitudeStart = this.longitude;
        double latitudeFinish = outra.getLatitude();
        double longitudeFinish = outra.getLongitude();
        
        double dLat = latitudeFinish - latitudeStart;
        double dLon = longitudeFinish - longitudeStart;
    
        double dist = Math.sqrt(dLat * dLat + dLon * dLon);
    
        // TODO: Opcional: Converter a distância para quilômetros assumindo uma aproximação de 111 km por grau
        // TODO: dist = dist * 111;
    
        return dist;
    }
    
}