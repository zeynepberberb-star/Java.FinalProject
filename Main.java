import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;


public class Main {
    public static void main (String[] args) throws FileNotFoundException {
        ArrayList<Hardware> inventory = new ArrayList<>();

        File file = new File("inventory.csv");// I chose a wider,denser format where I parse the columns

        try(Scanner scanner = new Scanner(file)) {

            while(scanner.hasNextLine()) {
                String line = scanner.nextLine();

                try{
                    String[] parts = line.split(",");

                    if(parts.length < 5) {
                        System.out.println("This line was skipped cuz it was broken or smth." + line);
                        continue;
                    }

                    String type = parts[0];
                    int partID = Integer.parseInt(parts[1]);
                    String name = parts[2];
                    int stockQuantity = Integer.parseInt(parts[3]);
                    double unitCost = Double.parseDouble(parts[4]);

                    Hardware item;

                    if(type.equals("Bearing")) {
                        double boreDiameter = Double.parseDouble(parts[5]);
                        double loadRating = Double.parseDouble(parts[6]);

                        item = new Bearing(partID, name, stockQuantity, unitCost, boreDiameter, loadRating);
                    }

                    else if(type.equals("Bolt")) {
                        double length = Double.parseDouble(parts[5]);
                        double diameter = Double.parseDouble(parts[6]);
                        String headType = parts[7];

                        item = new Bolt(length, diameter, partID, name, stockQuantity, unitCost);
                    }


                     else if(type.equals("DrillBit")) {
                        double diameter = Double.parseDouble(parts[5]);
                        String type1 = parts[6];

                        item = new DrillBit(diameter, type1, partID, name, stockQuantity, unitCost);
                    }

                    else if(type.equals("Gear")) {
                        int teethCount = Integer.parseInt(parts[5]);
                        String material = parts[6];
                        double pitchDiameter = Double.parseDouble(parts[7]);

                        item = new Gear(material, pitchDiameter, partID, name, stockQuantity, unitCost, teethCount);
                    }


                    else if(type.equals("Nut")) {
                        double diameter = Double.parseDouble(parts[5]);
                        double threadPitch = Double.parseDouble(parts[6]);

                        item = new Nut(diameter, threadPitch, partID, name, stockQuantity, unitCost);
                    }


                    else if(type.equals("Screwdriver")) {
                        double diameter = Double.parseDouble(parts[5]);
                        String type1= parts[6];//ndn type1 e dönüştürüp duruyo

                        item = new Screwdriver(diameter, type1, partID, name, stockQuantity, unitCost);
                    }

                    else if(type.equals("Screwdriverbit")) {
                        double diameter = Double.parseDouble(parts[5]);
                        String type1 = parts[6];

                        item = new Screwdriver(diameter, type1, partID, name, stockQuantity, unitCost);
                    }

                    else if(type.equals("ThreadedRod")) {
                        double diameter = Double.parseDouble(parts[5]);
                        double length = Double.parseDouble(parts[6]);
                        double threadPitch = Double.parseDouble(parts[7]);

                        item = new ThreadedRod(diameter, length, threadPitch, partID, name, stockQuantity, unitCost);
                    }

                    else if(type.equals("Washer")) {
                        double outerDiameter = Double.parseDouble(parts[5]);
                        double innerDiameter = Double.parseDouble(parts[6]);
                        double thickness = Double.parseDouble(parts[7]);

                        item = new Washer(outerDiameter, thickness, innerDiameter, partID, name, stockQuantity, unitCost);
                    }

                    else if(type.equals("Wire")) {
                        double gauge = Double.parseDouble(parts[5]);
                        double lengthMeters = Double.parseDouble(parts[6]);
                        String insulationColor = parts[7];

                        item = new Wire(gauge, lengthMeters, insulationColor, partID, name, stockQuantity, unitCost);
                    }

                }

                catch(IOException e) {
                    System.out.println("We couldn't read the inventory" + e.getMessage());
                }
            }
        }
    }
}
            