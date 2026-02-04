package com.cancherini.traveling_salesman_problem.infrastructure.loader;

import com.cancherini.traveling_salesman_problem.domain.model.City;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

@Component
public class CityLoader {

    public List<City> loadCities() {

        ClassPathResource resource =
                new ClassPathResource("data/cities.txt");

        try (Scanner scanner = new Scanner(resource.getInputStream()).useLocale(Locale.US)) {
            if (!scanner.hasNextInt()) {
                throw new IllegalStateException("Invalid file format: missing city count");
            }

            int numCities = scanner.nextInt();
            List<City> cities = new ArrayList<>(numCities);

            for (int i = 0; i < numCities; i++) {
                if (!scanner.hasNextDouble()) {
                    throw new IllegalStateException(
                            "Invalid longitude at city index " + i
                    );
                }
                double longitude = scanner.nextDouble();

                if (!scanner.hasNextDouble()) {
                    throw new IllegalStateException(
                            "Invalid latitude at city index " + i
                    );
                }
                double latitude = scanner.nextDouble();

                if (!scanner.hasNext()) {
                    throw new IllegalStateException(
                            "Missing city name at index " + i
                    );
                }
                String name = scanner.next();

                cities.add(new City(latitude, longitude, name));
            }

            System.out.println(">>> CityLoader.loadCities() called");

            return cities;

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Failed to load cities from classpath resource",
                    e
            );
        }
    }
}
