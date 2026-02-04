package com.cancherini.traveling_salesman_problem.ui;

import com.cancherini.traveling_salesman_problem.domain.model.City;
import com.cancherini.traveling_salesman_problem.domain.model.Travel;
import org.springframework.stereotype.Component;

import javax.swing.*;
import java.util.List;

@Component
public class MainWindow {

    private JFrame frame;
    private GraphView graphView;

    public void show(List<City> cities, Travel travel) {
        if (frame != null) {
            return; // evita abrir duas janelas
        }

        System.out.println(">>> MainWindow.show() called");

        graphView = new GraphView();
        graphView.refresh(cities, travel);

        frame = new JFrame("Travelling Salesman Problem");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(graphView);
        frame.pack(); // OBRIGATÓRIO
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void updateSolution(Travel solution) {
        if (graphView != null) {
            graphView.setBestTravel(solution);
            graphView.repaint();
        }
    }
}
