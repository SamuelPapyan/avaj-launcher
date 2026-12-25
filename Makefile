# **************************************************************************** #
#                                                                              #
#                                                         :::      ::::::::    #
#    Makefile                                           :+:      :+:    :+:    #
#                                                     +:+ +:+         +:+      #
#    By: spapyan <spapyan@student.42.fr>            +#+  +:+       +#+         #
#                                                 +#+#+#+#+#+   +#+            #
#    Created: 2026/07/02 15:45:54 by spapyan           #+#    #+#              #
#    Updated: 2026/07/02 15:45:54 by spapyan          ###   ########.fr        #
#                                                                              #
# **************************************************************************** #

NAME = avaj-launcher

SRC_DIR = src
BUILD_DIR = build
OUTPUT_FILE = simulation.txt
SOURCES_FILE = sources.txt

J = java
JFLAGS = -cp $(BUILD_DIR)
JC = javac
JCFLAGS = -d $(BUILD_DIR)

RM = rm -rf

all: $(NAME)

$(NAME): $(BUILD_DIR)
	find * -name "*.java" > $(SOURCES_FILE)
	$(JC) $(JCFLAGS) @$(SOURCES_FILE)

$(BUILD_DIR):
	mkdir -p $@

run:
	$(J) $(JFLAGS) io.github.samuelpapyan.avaj_launcher.simulator.Simulator scenarios/1.txt

clean:
	$(RM) $(BUILD_DIR) $(OUTPUT_FILE) $(SOURCES_FILE)

re: clean all

.PHONY: all clean re run