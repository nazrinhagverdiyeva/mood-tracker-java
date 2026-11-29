import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Scanner;

public class MoodTracker {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        ArrayList<Mood> moods = new ArrayList<>();

        while(true){
            System.out.println("""
                    a - Add mood
                    d - Delete mood
                    e - Edit mood notes
                    s - Search mood
                    M - Get all moods
                    w - Write to file
                    Exit - Quit""");

            String choice = scanner.nextLine().trim();


            if (choice.equals("a")){
                System.out.print("Mood name: ");
                String name = scanner.nextLine();

                System.out.print("Date (yyyy-MM-dd): ");
                String dateText = scanner.nextLine();          // 1) mətn kimi oxu: "2026-11-29"
                LocalDate date = LocalDate.parse(dateText);

                System.out.print("Time (HH:mm): ");
                String timeText = scanner.nextLine();          // "14:30"
                LocalTime time = LocalTime.parse(timeText);

                System.out.print("Notes: ");
                String notes = scanner.nextLine();

            }


            if (choice.equals("d")){
                System.out.println("1 - Delete all moods of a date");
                System.out.println("2 - Delete a specific mood");
                System.out.print("Choice: ");
                String sub = scanner.nextLine();

                if (sub.equals("1")) {
                    // Task 10: tarixə görə silmək
                    System.out.print("Date (yyyy-MM-dd): ");
                    LocalDate date = LocalDate.parse(scanner.nextLine());

                    int count = 0;
                    java.util.Iterator<Mood> it = moods.iterator();
                    while (it.hasNext()) {
                        Mood m = it.next();
                        if (m.getDate().equals(date)) {
                            it.remove();
                            count++;
                        }
                    }
                    System.out.println(count + " mood(s) deleted.");

                } else if (sub.equals("2")) {
                    // Task 11: bütün detallara görə silmək
                    System.out.print("Mood name: ");
                    String name = scanner.nextLine();
                    System.out.print("Date (yyyy-MM-dd): ");
                    LocalDate date = LocalDate.parse(scanner.nextLine());
                    System.out.print("Time (HH:mm): ");
                    LocalTime time = LocalTime.parse(scanner.nextLine());

                    boolean removed = moods.removeIf(m ->
                            m.getName().equalsIgnoreCase(name)
                                    && m.getDate().equals(date)
                                    && m.getTime().equals(time));

                    if (removed) {
                        System.out.println("Mood deleted.");
                    } else {
                        System.out.println("Not found");
                    }
                } else {
                    System.out.println("Invalid option");
                }
                break;
            }


            if (choice.equals("e")){
                System.out.print("Mood name: ");
                String editName = scanner.nextLine();

                System.out.print("Date (yyyy-MM-dd): ");
                LocalDate editDate = LocalDate.parse(scanner.nextLine());

                System.out.print("Time (HH:mm): ");
                LocalTime editTime = LocalTime.parse(scanner.nextLine());

                boolean found = false;
                for (Mood m : moods) {
                    if (m.getName().equalsIgnoreCase(editName)
                            && m.getDate().equals(editDate)
                            && m.getTime().equals(editTime)) {

                        System.out.print("New notes: ");
                        m.setNotes(scanner.nextLine());
                        System.out.println("Notes updated.");
                        found = true;
                        break;   // tapdıq, dövrü dayandır
                    }
                }
                if (!found) {
                    System.out.println("Not found");
                }
                break;
            }


            if (choice.equals("s")){
                System.out.println("1 - Search all moods of a date");
                System.out.println("2 - Search a specific mood");
                System.out.print("Choice: ");
                String sub = scanner.nextLine();

                if (sub.equals("1")) {
                    // Task 12: tarixə görə axtarış
                    System.out.print("Date (yyyy-MM-dd): ");
                    LocalDate date = LocalDate.parse(scanner.nextLine());

                    boolean found = false;
                    for (Mood m : moods) {
                        if (m.getDate().equals(date)) {
                            System.out.println("------------");
                            System.out.println(m);
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("No moods found for " + date);
                    }

                } else if (sub.equals("2")) {
                    // Task 13: bütün detallara görə axtarış
                    System.out.print("Mood name: ");
                    String name = scanner.nextLine();
                    System.out.print("Date (yyyy-MM-dd): ");
                    LocalDate date = LocalDate.parse(scanner.nextLine());
                    System.out.print("Time (HH:mm): ");
                    LocalTime time = LocalTime.parse(scanner.nextLine());

                    boolean found = false;
                    for (Mood m : moods) {
                        if (m.getName().equalsIgnoreCase(name)
                                && m.getDate().equals(date)
                                && m.getTime().equals(time)) {
                            System.out.println(m);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Not found");
                    }
                } else {
                    System.out.println("Invalid option");
                }
                break;
            }


            if (choice.equals("M")){
                if (moods.isEmpty()) {
                    System.out.println("No moods yet");
                } else {
                    for (Mood m : moods) {
                        System.out.println("------------");
                        System.out.println(m);   // avtomatik m.toString() çağırılır
                    }
                }
                break;
            }


            if (choice.equals("w")){
                try (PrintWriter writer = new PrintWriter(new FileWriter("moodtracker.txt"))) {
                    for (Mood m : moods) {
                        writer.println(m);
                        writer.println();   // moodlar arasında boş sətir
                    }
                    System.out.println(moods.size() + " mood(s) written to moodtracker.txt");
                } catch (IOException e) {
                    System.out.println("Error writing file: " + e.getMessage());
                }
                break;
            }
            if (choice.equalsIgnoreCase("Exit")) {
                System.out.println("Thank you for using Mood Tracker!");
                break;
            }
        }
    }
}
