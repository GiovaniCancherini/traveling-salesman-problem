package com.cancherini.traveling_salesman_problem.application;

import com.cancherini.traveling_salesman_problem.algorithm.GeneticAlgorithm;
import com.cancherini.traveling_salesman_problem.domain.model.City;
import com.cancherini.traveling_salesman_problem.domain.model.Travel;
import com.cancherini.traveling_salesman_problem.infrastructure.loader.CityLoader;
import com.cancherini.traveling_salesman_problem.ui.MainWindow;
import jakarta.annotation.PostConstruct;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import javax.swing.*;
import java.util.*;

@Service
public class AppStart implements CommandLineRunner {


    private final MainWindow mainWindow;
    private final GeneticAlgorithm geneticAlgorithm;
    private final CityLoader cityLoader;

    public AppStart(MainWindow mainWindow, GeneticAlgorithm geneticAlgorithm, CityLoader cityLoader) {
        this.mainWindow = mainWindow;
        this.geneticAlgorithm = geneticAlgorithm;
        this.cityLoader = cityLoader;
    }

    @PostConstruct
    public void test() {
        System.out.println("AppStart bean created");
    }

    @Override
    public void run(String... args) {

        System.out.println(">>> CommandLineRunner RUNNING");

        // 1. carregar dados
        List<City> cities = cityLoader.loadCities();

        // 2. abrir a UI imediatamente
        SwingUtilities.invokeLater(() -> {
            mainWindow.show(cities, null);
        });

        // 3. rodar o algoritmo em background
        new Thread(() -> {
            //System.out.println(">>> GA thread started");

            Travel solution = geneticAlgorithm.solve(cities);

            //System.out.println(">>> GA finished");

            // 4. atualizar UI quando terminar
            SwingUtilities.invokeLater(() -> {
                mainWindow.updateSolution(solution);
            });

        }, "ga-worker").start();
    }
}
