/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   Balloon.java                                       :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: spapyan <spapyan@student.42.fr>            +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2026/06/22 17:02:29 by spapyan           #+#    #+#             */
/*   Updated: 2026/06/22 17:02:29 by spapyan          ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package io.github.samuelpapyan.avaj_launcher.aircraft;

import io.github.samuelpapyan.avaj_launcher.simulator.Coordinates;

public class Balloon extends Aircraft  {
	
	public Balloon(long id, String name, Coordinates coordinates) {
		super (id, name, coordinates);
	}

	@Override
	public void updateConditions() {
		String currentWeather = weatherTower.getWeather(coordinates);
		if (currentWeather == "fog") {
			fileHandler.addToOutput(String.format("%s: foggy conditions, staying in close communication.", getIdentity()));
			coordinates.modifyHeightBy(-3);
		} else if (currentWeather == "rain") {
			fileHandler.addToOutput(String.format("%s: flying through a rain shower, but the balloon is handling it fine.", getIdentity()));
			coordinates.modifyHeightBy(-5);
		} else if (currentWeather == "snow") {
			fileHandler.addToOutput(String.format("%s: descending through snow.", getIdentity()));
			coordinates.modifyHeightBy(-15);
		} else {
			fileHandler.addToOutput(String.format("%s: beautiful weather for a smooth ascent.", getIdentity()));
			coordinates.modifyLongitudeBy(2);
			coordinates.modifyHeightBy(4);
		}
		super.updateConditions();
	}
}