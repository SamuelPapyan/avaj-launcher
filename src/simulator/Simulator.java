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

package simulator;

import aircraft.AircraftFactory;
import coordinates.Coordinates;
import exceptions.InvalidArgumentsException;
import file.FileHandler;
import tower.WeatherTower;
import validator.Validator;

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