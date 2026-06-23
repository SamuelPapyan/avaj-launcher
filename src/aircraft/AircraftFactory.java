/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   AircraftFactory.java                               :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: spapyan <spapyan@student.42.fr>            +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2026/06/22 17:09:38 by spapyan           #+#    #+#             */
/*   Updated: 2026/06/22 17:09:38 by spapyan          ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package src.aircraft;

import src.Coordinates;
import src.Simulator.SimulationException;

public class AircraftFactory {
    public static Flyable newAircraft(String type, String name, int longitude, int latitude, int height)
        throws SimulationException {
            if ((longitude < 0) || (latitude < 0) || (height < 0)) {
                throw new SimulationException("Error: Cannot have negative coordinates for aircrafts");
            }

            if (height > 100) {
                height = 100;
            }
            Coordinates coordinates = new Coordinates(longitude, latitude, height);

            if (type.toLowerCase().equals("helicopter")) {
                System.out.println(type + " " + name + " has been created.");
			    return new Helicopter(name, coordinates);
            }
            else if (type.toLowerCase().equals("jetplane")) {
                System.out.println(type + " " + name + "  has been created.");
                return new JetPlane(name, coordinates);
            }
            else if (type.toLowerCase().equals("balloon") || type.toLowerCase().equals("baloon") ) {
                System.out.println(type + " " + name + "  has been created.");
                return new Balloon(name, coordinates);
            }
            return null;
        }
}