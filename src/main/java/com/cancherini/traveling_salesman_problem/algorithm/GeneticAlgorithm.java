package com.cancherini.traveling_salesman_problem.algorithm;

import com.cancherini.traveling_salesman_problem.algorithm.genetic.Population;
import com.cancherini.traveling_salesman_problem.domain.model.City;
import com.cancherini.traveling_salesman_problem.domain.model.Travel;
import lombok.Setter;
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
    private final Population population;
    // === OPCIONAL: UI injeta isso ===
    @Setter
    private Consumer<Travel> onUpdate; // callback opcional=

    public GeneticAlgorithm(Population population) {
        this.population = population;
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
}
