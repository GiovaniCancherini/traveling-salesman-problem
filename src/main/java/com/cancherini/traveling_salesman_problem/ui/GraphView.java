package com.cancherini.traveling_salesman_problem.ui;

import com.cancherini.traveling_salesman_problem.domain.model.City;
import com.cancherini.traveling_salesman_problem.domain.model.Travel;
import org.springframework.stereotype.Component;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class GraphView extends JPanel {

    private static final int MARGIN = 50;
    private static final int POINT_SIZE = 10;

    private List<City> cities;
    private Travel bestTravel;

    public void refresh(List<City> cities, Travel bestTravel) {
        this.cities = cities;
        this.bestTravel = bestTravel;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (cities == null) return;

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(Color.decode("#252526"));
        g2.fillRect(0, 0, getWidth(), getHeight());

        int width = getWidth() - 2 * MARGIN;
        int height = getHeight() - 2 * MARGIN;

        double minX = cities.stream().mapToDouble(City::getLongitude).min().orElse(0);
        double maxX = cities.stream().mapToDouble(City::getLongitude).max().orElse(1);
        double minY = cities.stream().mapToDouble(City::getLatitude).min().orElse(0);
        double maxY = cities.stream().mapToDouble(City::getLatitude).max().orElse(1);

        double scaleX = width / (maxX - minX);
        double scaleY = height / (maxY - minY);

        // cities
        g2.setColor(Color.decode("#924dbf"));
        for (City c : cities) {
            int x = MARGIN + (int) ((c.getLongitude() - minX) * scaleX);
            int y = MARGIN + (int) ((c.getLatitude() - minY) * scaleY);
            g2.fillOval(x - POINT_SIZE / 2, y - POINT_SIZE / 2,
                    POINT_SIZE, POINT_SIZE);
        }

        // route (only if exists)
        if (bestTravel != null) {
            g2.setColor(Color.decode("#1b7979"));
            var route = bestTravel.getRoute();

            for (int i = 0; i < route.size(); i++) {
                City a = route.get(i);
                City b = route.get((i + 1) % route.size());

                int x1 = MARGIN + (int) ((a.getLongitude() - minX) * scaleX);
                int y1 = MARGIN + (int) ((a.getLatitude() - minY) * scaleY);
                int x2 = MARGIN + (int) ((b.getLongitude() - minX) * scaleX);
                int y2 = MARGIN + (int) ((b.getLatitude() - minY) * scaleY);

                g2.drawLine(x1, y1, x2, y2);
            }
        }
    }

    void setBestTravel(Travel bestTravel) {
        this.bestTravel = bestTravel;
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(1000, 800);
    }
}
