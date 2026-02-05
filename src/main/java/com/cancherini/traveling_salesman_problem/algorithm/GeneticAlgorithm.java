package com.cancherini.traveling_salesman_problem.algorithm;

import com.cancherini.traveling_salesman_problem.algorithm.genetic.CrossoverStrategy;
import com.cancherini.traveling_salesman_problem.algorithm.genetic.MutationStrategy;
import com.cancherini.traveling_salesman_problem.algorithm.genetic.Population;
import com.cancherini.traveling_salesman_problem.algorithm.genetic.SelectionStrategy;
import com.cancherini.traveling_salesman_problem.domain.model.City;
import com.cancherini.traveling_salesman_problem.domain.model.Travel;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class GeneticAlgorithm implements TspSolver {
    private final static int MAX_GENERATIONS = Integer.MAX_VALUE;
    private final static Random RANDOM = new Random();
    private final Population population;
    private final SelectionStrategy selectionStrategy;
    private final CrossoverStrategy crossoverStrategy;
    private final MutationStrategy mutationStrategy;

    public GeneticAlgorithm(Population population, SelectionStrategy selectionStrategy, CrossoverStrategy crossoverStrategy, MutationStrategy mutationStrategy) {
        this.population = population;
        this.selectionStrategy = selectionStrategy;
        this.crossoverStrategy = crossoverStrategy;
        this.mutationStrategy = mutationStrategy;
    }

    @Override
    public Travel solve(List<City> cities) {
        // 1. solução inicial aleatória
        List<City> shuffled = new ArrayList<>(cities);
        Collections.shuffle(shuffled);
        Travel current = new Travel(shuffled);

        Travel best = current.copy();

        for (int i = 0; i < MAX_GENERATIONS; i++) {

            // 2. gera vizinho
            Travel candidate = current.copy();

            int a = RANDOM.nextInt(cities.size());
            int b = RANDOM.nextInt(cities.size());
            while (a == b) {
                b = RANDOM.nextInt(cities.size());
            }

            candidate.swapCities(a, b);

            // 3. aceita se melhor
            if (candidate.getDistance() < current.getDistance()) {
                current = candidate;

                if (current.getDistance() < best.getDistance()) {
                    best = current.copy();
                }
            }

            // (opcional) log ou callback visual
            if (i % 10_000 == 0) {
                System.out.printf("iter %d | best = %.2f%n", i, best.getDistance());
            }
        }
        return best;
    }

    public Travel oldSolve(List<City> cities) {
        System.out.println(">>> solve() started");

        // 1. população inicial
        List<Travel> populationCurrent = population.initiatePopulation(cities);

        Travel current = populationCurrent.getFirst();

        // 2. loop evolutivo
        for (int generation = 0; generation < MAX_GENERATIONS; generation++) {
            // ordenar por fitness (menor distância é melhor)
            populationCurrent.sort(
                    Comparator.comparingDouble(Travel::getDistance)
            );

            // selecionar elites
            List<Travel> elites = selectionStrategy.applyElitism(populationCurrent);

            // nova população começa com elites
            List<Travel> newPopulation = new ArrayList<>(elites);

            // gerar filhos até completar população
            while (newPopulation.size() < Population.POPULATION_LENGTH) {

                Travel parent1 = selectionStrategy.choiceParent(populationCurrent);
                Travel parent2 = selectionStrategy.choiceParent(populationCurrent);

                Travel child = crossoverStrategy.crossover(parent1, parent2);

                child = mutationStrategy.mutate(child);

                newPopulation.add(child);
            }

            // substitui população
            populationCurrent = newPopulation;
        }

        System.out.println(">>> solve() finished");

        // 3. retorna o melhor da última população
        return populationCurrent.stream()
                .min(Comparator.comparingDouble(Travel::getDistance))
                .orElseThrow();
    }
}