/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   WeatherTower.java                                  :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: spapyan <spapyan@student.42.fr>            +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2026/06/22 16:06:08 by spapyan           #+#    #+#             */
/*   Updated: 2026/06/22 16:06:08 by spapyan          ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package tower;

import coordinates.Coordinates;
import weather.WeatherProvider;

public class WeatherTower extends Tower {
    public String getWeather(Coordinates coordinates) {
        return WeatherProvider.getInstance().getCurrentWeather(coordinates);
    }

    public void changeWeather() {
        conditionChanged();
    }
}