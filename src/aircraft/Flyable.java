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

package src.aircraft;

import src.WeatherTower;

public interface Flyable {
    void updateConditions();
    void registerTower(WeatherTower weatherTower);
}