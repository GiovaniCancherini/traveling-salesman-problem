package com.cancherini.traveling_salesman_problem.algorithm.genetic;

import com.cancherini.traveling_salesman_problem.domain.model.City;
import com.cancherini.traveling_salesman_problem.domain.model.Travel;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component
public class SelectionStrategy {
    private final static int TOURNAMENT_LENGTH = 5;
    private static final int NUM_LIMIT = 10;
    private final static Random RANDOM = new Random();

    public static Travel choiceParent(List<Travel> population) {
        List<Travel> tournament = new ArrayList<>(TOURNAMENT_LENGTH);
        for (int i = 0; i < TOURNAMENT_LENGTH; i++) {
            tournament.add(population.get(RANDOM.nextInt(population.size())));
        }
        tournament.sort(Comparator.comparingDouble(Travel::getDistance));
        return tournament.getFirst();
    }

    public static void swapWorsts(List<Travel> population) {
        int n = population.size();
        int worstsNumber = Math.max(5, n / 10);
        List<Travel> worsts = population.subList(n - worstsNumber, n);

        for (Travel travel : worsts) {
            int start = RANDOM.nextInt(travel.getRoute().size());
            int end = RANDOM.nextInt(travel.getRoute().size());

            if (start > end) {
                int temp = start;
                start = end;
                end = temp;
            }

            List<City> route = travel.getRoute();
            Collections.reverse(route.subList(start, end));
        }
    }

    public static List<Travel> applyElitism(List<Travel> population) {
        return population.stream()
                .sorted(Comparator.comparingDouble(Travel::getDistance))
                .limit(NUM_LIMIT)
                .collect(Collectors.toList());
    }
}
