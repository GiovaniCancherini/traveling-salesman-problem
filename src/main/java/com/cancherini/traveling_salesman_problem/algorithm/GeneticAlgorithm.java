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
    private final static int MAX_GENERATIONS = 100_000;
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
        System.out.println(">>> solve() started");

        // 1. população inicial
        List<Travel> populationCurrent = population.initiatePopulation(cities);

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

                Travel child =
                        crossoverStrategy.crossover(parent1, parent2);

                child =
                        mutationStrategy.mutate(child);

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