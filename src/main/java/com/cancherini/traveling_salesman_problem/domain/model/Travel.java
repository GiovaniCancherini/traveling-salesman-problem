package com.cancherini.traveling_salesman_problem.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class Travel {
    private List<City> route;
    private double distance = -1;

    public Travel(List<City> route) {
        this.route = new ArrayList<>(route);
        this.distance = calcularDistance();
    }

    public double getDistance() {
        if (distance == -1) {
            distance = calcularDistance();
        }
        return distance;
    }

    private double calcularDistance() {
        double totalDistance = 0;
        for (int i = 0; i < route.size(); i++) {
            City origin = route.get(i);
            City destination = route.get((i + 1) % route.size());
            totalDistance += origin.getDistanceTo(destination);
        }
        return totalDistance;
    }

    public void swapCities(int i, int j) {
        Collections.swap(route, i, j);
        distance = -1;
    }

    public void invertSegment(int init, int end) {
        while (init < end) {
            swapCities(init, end);
            init++;
            end--;
        }
        distance = -1;
    }

    public Travel copy() {
        return new Travel(new ArrayList<>(this.route));
    }

    @Override
    public String toString() {
        return "Travel {" + "route=" + route + ", distance=" + getDistance() + '}';
    }
}
