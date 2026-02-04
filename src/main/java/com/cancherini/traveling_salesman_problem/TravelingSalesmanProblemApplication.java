package com.cancherini.traveling_salesman_problem;

import com.cancherini.traveling_salesman_problem.application.AppStart;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.swing.SwingUtilities;

@SpringBootApplication
public class TravelingSalesmanProblemApplication {

	static void main(String[] args) {
		var context = SpringApplication.run(
				TravelingSalesmanProblemApplication.class, args
		);

		SwingUtilities.invokeLater(context.getBean(AppStart.class)::run);
	}
}
