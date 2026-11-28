package databases;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Databases {
    private Scanner scan;
    private File inventoryFile = new File("src/databases/inventory.txt");
    private static HashMap<String, Integer> inventory = new HashMap<>();

    public Databases() throws FileNotFoundException {
        scan = new Scanner(inventoryFile);
        while(scan.hasNextLine()) {
            String[] newEntry = scan.nextLine().split(", ");
            inventory.put(newEntry[0], Integer.parseInt(newEntry[1]));
        }
        scan.close();

        //TODO: Repeat for all databases - better way?

    }

    public static boolean checkInStock(String id, int toRemove) {
        return inventory.get(id) >= toRemove;
    }

    public static void updateStock(String id, int modifier) {
        inventory.replace(id, inventory.get(id) + modifier);
    }

    //Better way?
    public void writeToDatabases() throws IOException {
        FileWriter writer;
        String toWrite = "";
        writer = new FileWriter(inventoryFile);
        for(Map.Entry<String, Integer> elements : inventory.entrySet()) {
            toWrite += elements.getKey() + ", " + elements.getValue() + "\n";
        }
    }
}
