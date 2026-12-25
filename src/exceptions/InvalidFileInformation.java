/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   InvalidFileInformation.java                        :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: spapyan <spapyan@student.42.fr>            +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2026/07/02 15:02:08 by spapyan           #+#    #+#             */
/*   Updated: 2026/07/02 15:02:08 by spapyan          ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package io.github.samuelpapyan.avaj_launcher.exceptions;

public class InvalidFileInformation extends Exception {
    public InvalidFileInformation() {
        super("One of the information contained in the scenario file is not valid");
    }

    public InvalidFileInformation(String message) {
        super(message);
    }

    public InvalidFileInformation(Throwable cause) {
        super(cause);
    }

    public InvalidFileInformation(String message, Throwable cause) {
        super(message, cause);
    }
}