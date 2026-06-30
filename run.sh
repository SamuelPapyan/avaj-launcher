find * -name "*.java" > sources.txt
javac @sources.txt
rm sources.txt
find * -name "*.class" > classes.txt
java -cp . src.Simulator simulator.txt
rm $(cat classes.txt)
rm classes.txt