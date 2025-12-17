import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

public class Main {

    public static void main(String[] args) {
        String fileName = "employees.txt";

        ArrayList<String> employees = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    employees.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        System.out.println("Collection size: " + employees.size());

        System.out.println("\n1) Classic for loop:");
        for (int i = 0; i < employees.size(); i++) {
            System.out.println((i + 1) + ". " + employees.get(i));
        }

        System.out.println("\n2) For-each loop:");
        int idx = 1;
        for (String emp : employees) {
            System.out.println(idx + ". " + emp);
            idx++;
        }

        System.out.println("\n3) Iterator:");
        Iterator<String> it = employees.iterator();
        int num = 1;
        while (it.hasNext()) {
            System.out.println(num + ". " + it.next());
            num++;
        }
    }
}