/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   Simulator.java                                     :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: spapyan <spapyan@student.42.fr>            +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2026/06/22 17:19:08 by spapyan           #+#    #+#             */
/*   Updated: 2026/06/22 17:19:08 by spapyan          ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package io.github.samuelpapyan.avaj_launcher.simulator;

import io.github.samuelpapyan.avaj_launcher.aircraft.AircraftFactory;
import io.github.samuelpapyan.avaj_launcher.simulator.Coordinates;
import io.github.samuelpapyan.avaj_launcher.exceptions.InvalidArgumentsException;
import io.github.samuelpapyan.avaj_launcher.file.FileHandler;
import io.github.samuelpapyan.avaj_launcher.tower.WeatherTower;
import io.github.samuelpapyan.avaj_launcher.validator.Validator;

public class Simulator {
    public static void main(String[] args) {
        try {
            if (args.length < 1)
                return;
            Validator validator = new Validator();
            validator.parseFile(args[0]);
            WeatherTower weatherTower = new WeatherTower();
            for (Validator.AircraftInfo ai: validator.getAircraftInfo()) {
                Coordinates c = new Coordinates(ai.getLongitude(), ai.getLatitude(), ai.getHeight());
                AircraftFactory.getInstance().newAircraft(ai.getType(), ai.getName(), c)
                    .registerTower(weatherTower);
            }
            for (int i = 0; i < validator.getIterations(); i++) {
                weatherTower.changeWeather();
            }
            FileHandler.getInstance().writeOutputToFile();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }       
    }
}