/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   WeatherProvider.java                               :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: spapyan <spapyan@student.42.fr>            +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2026/06/22 16:11:46 by spapyan           #+#    #+#             */
/*   Updated: 2026/06/22 16:11:46 by spapyan          ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package io.github.samuelpapyan.avaj_launcher.weather;

import io.github.samuelpapyan.avaj_launcher.simulator.Coordinates;

public final class WeatherProvider {
    private static WeatherProvider instance;
    private String[] weather;

    private WeatherProvider() {
        weather = new String[]{"fog", "rain", "snow", "sun"};
    }

    public static WeatherProvider getInstance() {
        if (instance == null) {
            instance = new WeatherProvider();
        }
        return instance;
    }

    public String getCurrentWeather(Coordinates coordinates) {
        long i = (coordinates.getLongitude() + coordinates.getLatitude() + coordinates.getHeight() + System.nanoTime()) % weather.length;
        return weather[(int) i];
    }
}