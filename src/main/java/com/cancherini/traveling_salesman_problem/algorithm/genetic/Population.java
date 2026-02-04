package com.cancherini.traveling_salesman_problem.algorithm.genetic;

import com.cancherini.traveling_salesman_problem.domain.model.City;
import com.cancherini.traveling_salesman_problem.domain.model.Travel;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
public class Population {
    public final static int POPULATION_LENGTH = 50;

    public List<Travel> initiatePopulation(List<City> cities) {

        List<Travel> population = new ArrayList<>(POPULATION_LENGTH);
        for (int i = 0; i < POPULATION_LENGTH; i++) {
            Collections.shuffle(cities);
            population.add(new Travel(new ArrayList<>(cities)));
        }
        return population;
    }
}
