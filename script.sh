for file in scenarios/*; do
  echo -e "\e[33mrunning program on ${file}:\e[0m"
  java -cp build io.github.samuelpapyan.avaj_launcher.simulator.Simulator ${file}
done