/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   Aircraft.java                                      :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: spapyan <spapyan@student.42.fr>            +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2026/06/22 16:45:09 by spapyan           #+#    #+#             */
/*   Updated: 2026/06/22 16:45:09 by spapyan          ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package io.github.samuelpapyan.avaj_launcher.aircraft;

import io.github.samuelpapyan.avaj_launcher.simulator.Coordinates;
import io.github.samuelpapyan.avaj_launcher.file.FileHandler;

public class Aircraft extends Flyable{
    protected long id;
    protected String name;
    protected Coordinates coordinates;
    protected FileHandler fileHandler;

    protected Aircraft(long id, String name, Coordinates coordinates) {
        this.id = id;
        this.name = name;
        this.coordinates = coordinates;
        fileHandler = FileHandler.getInstance();
    }

    @Override
    public String getIdentity() {
        return String.format("%s#%s(%d)", getClass().getSimpleName(), name, id);
    }

    @Override
    public void updateConditions() {
        if (coordinates.getHeight() == 0) {
            fileHandler.addToOutput(String.format("%s: I am landing!", getIdentity()));
            weatherTower.unregister(this);
        }
    }
}