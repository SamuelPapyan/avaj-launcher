/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   Flyable.java                                       :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: spapyan <spapyan@student.42.fr>            +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2026/06/22 16:05:02 by spapyan           #+#    #+#             */
/*   Updated: 2026/06/22 16:05:02 by spapyan          ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package aircraft;

import tower.WeatherTower;

public abstract class Flyable {
    protected WeatherTower weatherTower;

    public abstract String getIdentity();

    public abstract void updateConditions();

    public void registerTower(WeatherTower weatherTower) {
        this.weatherTower = weatherTower;
        this.weatherTower.register(this);
    }
}