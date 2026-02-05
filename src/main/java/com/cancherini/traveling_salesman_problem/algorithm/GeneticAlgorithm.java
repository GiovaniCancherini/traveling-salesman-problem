package com.cancherini.traveling_salesman_problem.algorithm;

import com.cancherini.traveling_salesman_problem.algorithm.genetic.CrossoverStrategy;
import com.cancherini.traveling_salesman_problem.algorithm.genetic.MutationStrategy;
import com.cancherini.traveling_salesman_problem.algorithm.genetic.Population;
import com.cancherini.traveling_salesman_problem.algorithm.genetic.SelectionStrategy;
import com.cancherini.traveling_salesman_problem.domain.model.City;
import com.cancherini.traveling_salesman_problem.domain.model.Travel;
import org.springframework.stereotype.Component;

import javax.swing.SwingUtilities;
import java.util.*;
import java.util.function.Consumer;

@Component
public class GeneticAlgorithm implements TspSolver {

    private static final int MAX_GENERATIONS = Integer.MAX_VALUE;
    private static final Random RANDOM = new Random();

    // === CONTROLE DE UI (NOVO) ===
    private static final long UI_INTERVAL_MS = 30; // ~33 FPS
    private long lastUiUpdate = 0;
    private Consumer<Travel> onUpdate; // callback opcional

    private final Population population;
    private final SelectionStrategy selectionStrategy;
    private final CrossoverStrategy crossoverStrategy;
    private final MutationStrategy mutationStrategy;

    public GeneticAlgorithm(
            Population population,
            SelectionStrategy selectionStrategy,
            CrossoverStrategy crossoverStrategy,
            MutationStrategy mutationStrategy
    ) {
        this.population = population;
        this.selectionStrategy = selectionStrategy;
        this.crossoverStrategy = crossoverStrategy;
        this.mutationStrategy = mutationStrategy;
    }

    // === OPCIONAL: UI injeta isso ===
    public void setOnUpdate(Consumer<Travel> onUpdate) {
        this.onUpdate = onUpdate;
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

                    // === ATUALIZA UI COM THROTTLE (NOVO) ===
                    notifyUiIfNeeded(best);
                }
            }

            // log eventual
            if (i % 10_000 == 0) {
                System.out.printf("iter %d | best = %.2f%n", i, best.getDistance());
            }
        }

        // garante última atualização
        notifyUiForce(best);

        return best;
    }

    // ============================
    // ===== MÉTODOS DE UI ========
    // ============================

    private void notifyUiIfNeeded(Travel best) {
        if (onUpdate == null) return;

        long now = System.currentTimeMillis();
        if (now - lastUiUpdate >= UI_INTERVAL_MS) {
            lastUiUpdate = now;

            Travel snapshot = best.copy();
            SwingUtilities.invokeLater(() -> onUpdate.accept(snapshot));
        }
    }

    private void notifyUiForce(Travel best) {
        if (onUpdate == null) return;

        Travel snapshot = best.copy();
        SwingUtilities.invokeLater(() -> onUpdate.accept(snapshot));
    }

    // ============================
    // ===== CÓDIGO ANTIGO ========
    // ============================

    public Travel oldSolve(List<City> cities) {
        System.out.println(">>> solve() started");

        List<Travel> populationCurrent = population.initiatePopulation(cities);
        Travel current = populationCurrent.getFirst();

        for (int generation = 0; generation < MAX_GENERATIONS; generation++) {

            populationCurrent.sort(
                    Comparator.comparingDouble(Travel::getDistance)
            );

            List<Travel> elites = selectionStrategy.applyElitism(populationCurrent);
            List<Travel> newPopulation = new ArrayList<>(elites);

            while (newPopulation.size() < Population.POPULATION_LENGTH) {

                Travel parent1 = selectionStrategy.choiceParent(populationCurrent);
                Travel parent2 = selectionStrategy.choiceParent(populationCurrent);

                Travel child = crossoverStrategy.crossover(parent1, parent2);
                child = mutationStrategy.mutate(child);

                newPopulation.add(child);
            }

            populationCurrent = newPopulation;
        }

        System.out.println(">>> solve() finished");

        return populationCurrent.stream()
                .min(Comparator.comparingDouble(Travel::getDistance))
                .orElseThrow();
    }
}
