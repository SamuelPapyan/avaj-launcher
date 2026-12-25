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

package io.github.samuelpapyan.avaj_launcher.aircraft;

import io.github.samuelpapyan.avaj_launcher.simulator.Coordinates;

public final class AircraftFactory {
    private static AircraftFactory instance;
    private static long currentId = 0;

    public static AircraftFactory getInstance() {
        if (instance == null) {
            instance = new AircraftFactory();
        }
        return instance;
    }

    public Flyable newAircraft(String type, String name, Coordinates coordinates) {
        Flyable flyable;
        if (type.equals("Balloon")) {
            flyable = new Balloon(currentId, name, coordinates);
        } else if (type.equals("Helicopter")) {
            flyable = new Helicopter(currentId, name, coordinates);
        } else {
            flyable = new JetPlane(currentId, name, coordinates);
        }
        currentId++;
        return flyable;
    }
}