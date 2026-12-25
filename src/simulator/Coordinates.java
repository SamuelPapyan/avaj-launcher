/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   Coordinates.java                                   :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: spapyan <spapyan@student.42.fr>            +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2026/06/22 16:04:35 by spapyan           #+#    #+#             */
/*   Updated: 2026/06/22 16:04:35 by spapyan          ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package io.github.samuelpapyan.avaj_launcher.simulator;

public class Coordinates {
    private int longitude;
    private int latitude;
    private int height;

    Coordinates(int longitude, int latitude, int height) {
        this.longitude = longitude;
        this.latitude = latitude;
        this.height = height;
    }

    public int getLongitude() {
        return longitude;
    }

    public int getLatitude() {
        return latitude;
    }

    public int getHeight() {
        return height;
    }

    public void modifyLongitudeBy(int value) {
        longitude += value;
    }
    
    public void modifyLatitudeBy(int value) {
        latitude += value;
    }

    public void modifyHeightBy(int value) {
        if (height + value > 100)
            height = 100;
        else if (height + value < 0)
            height = 0;
        else
            height += value;
    }
}