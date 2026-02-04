package com.cancherini.traveling_salesman_problem.algorithm.genetic;

import com.cancherini.traveling_salesman_problem.domain.model.City;
import com.cancherini.traveling_salesman_problem.domain.model.Travel;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

@Component
public class CrossoverStrategy {
    private final static Random RANDOM = new Random();

    public static Travel crossover(Travel parent1, Travel parent2) {
        List<City> parentRoute1 = parent1.getRoute();
        List<City> parentRoute2 = parent2.getRoute();
        List<City> childRoute = new ArrayList<>(Collections.nCopies(parentRoute1.size(), null));

        int startPos = RANDOM.nextInt(parentRoute1.size());
        int endPos = RANDOM.nextInt(parentRoute1.size());

        if (startPos > endPos) {
            int temp = startPos;
            startPos = endPos;
            endPos = temp;
        }

        // Copy the segment from the first father to the son.
        for (int i = startPos; i <= endPos; i++) {
            childRoute.set(i, parentRoute1.get(i));
        }

        // Fill in the rest of the child's information according to the second parent's instructions.
        int currentIndex = (endPos + 1) % parentRoute2.size();
        for (int i = 0; i < parentRoute2.size(); i++) {
            City city = parentRoute2.get((endPos + 1 + i) % parentRoute2.size());
            if (!childRoute.contains(city)) {
                childRoute.set(currentIndex, city);
                currentIndex = (currentIndex + 1) % parentRoute2.size();
            }
        }
        return new Travel(childRoute);
    }
}
