package com.cancherini.traveling_salesman_problem.algorithm;

import com.cancherini.traveling_salesman_problem.domain.model.City;
import com.cancherini.traveling_salesman_problem.domain.model.Travel;

import java.util.List;

public interface TspSolver {
    Travel solve(List<City> cities);
}