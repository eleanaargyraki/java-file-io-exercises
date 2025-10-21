package gr.aueb.cf.ch9;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Paths;

/**
 * This program uses BufferedReader to read a text file that contains information
 * about locations (name, latitude, longitude), and then uses a PrintSteam to write
 * the information inside a new text file in an organized way.
 */
public class LocationFileApp {
    public static void main(String[] args) {


        try (BufferedReader bf = new BufferedReader(new FileReader("C:/tmp/locations.txt"));
        PrintStream ps = new PrintStream(Paths.get("C:/tmp/locations_new.txt").toFile(), "UTF-8")) {
            String line;

            while ((line = bf.readLine()) != null) {
                String[] locations;
                locations = line.split("\\s*,\\s*");
                format(ps, locations);
            }
        } catch (IOException exception) {
            exception.printStackTrace();
        }
    }

    /**
     * This method is a simple print method that takes a PrintStream and
     * a String array as input and prints the information in a formatted way.
     * @param ps
     * @param tokens
     */
    public static void format (PrintStream ps, String[] tokens) {
        ps.printf("{ location: '%s', latitude: %s, longitude: %s }", tokens[0], tokens[1], tokens[2]);
    }
}
