package com.cancherini.traveling_salesman_problem.algorithm.genetic;

import com.cancherini.traveling_salesman_problem.domain.model.City;
import com.cancherini.traveling_salesman_problem.domain.model.Travel;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class MutationStrategy {
    private final static double MUTATE_TAX = 0.01;
    private final static Random RANDOM = new Random();

    public static Travel applySimpleMutate(Travel travel) {
        if (RANDOM.nextDouble() < MUTATE_TAX) {
            int init = RANDOM.nextInt(travel.getRoute().size());
            int end = RANDOM.nextInt(travel.getRoute().size());
            if (init != end) {
                travel.invertSegment(Math.min(init, end), Math.max(init, end));
            }
        }
        return travel;
    }

    public static Travel mutate(Travel individual) {
        List<City> route = new ArrayList<>(individual.getRoute());
        for (int i = 0; i < route.size(); i++) {
            if (RANDOM.nextDouble() < MUTATE_TAX) {
                int j = RANDOM.nextInt(route.size());
                Collections.swap(route, i, j);
            }
        }
        // Reverse sub-route
        if (RANDOM.nextDouble() < MUTATE_TAX) {
            int start = RANDOM.nextInt(route.size());
            int end = RANDOM.nextInt(route.size());
            if (start > end) {
                int temp = start;
                start = end;
                end = temp;
            }
            Collections.reverse(route.subList(start, end));
        }
        return new Travel(route);
    }
}
