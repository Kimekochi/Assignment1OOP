import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = 0;
        while (n <= 0) {
            if (!scanner.hasNextLine()) {
                return;
            }
            String line = scanner.nextLine();
            try {
                n = Integer.parseInt(line);
                if (n <= 0) {
                    System.out.println("Error: number must be positive");
                }
            }
            catch (NumberFormatException e) {
                System.out.println("Error: invalid number");
            }
        }

        LockerRoom room = new LockerRoom(n);

        int added = 0;
        while (added < n && scanner.hasNext()) {
            String token = scanner.next();
            try {
                int size = Integer.parseInt(token);
                System.out.println(room.addLocker(size));
                added++;
            } catch (NumberFormatException e) {
                System.out.println("Error: invalid locker size");
            }
        }
        scanner.nextLine();

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.isEmpty()) {
                continue;
            }

            String[] words = line.split(" ");
            String cmd = words[0];

            if (cmd.equals("put")) {
                if (words.length != 3) {
                    System.out.println("Error: use put <name> <size>");
                    continue;
                }
                try {
                    String name = words[1];
                    int bagSize = Integer.parseInt(words[2]);
                    Student student = new Student(name, bagSize);
                    System.out.println(room.put(student));
                }
                catch (NumberFormatException e) {
                    System.out.println("Error: bag size must be a number");
                }
                catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            } else if (cmd.equals("take")) {
                if (words.length != 2) {
                    System.out.println("Error: use take <name>");
                    continue;
                }
                System.out.println(room.take(words[1]));
            } else if (cmd.equals("where")) {
                if (words.length != 2) {
                    System.out.println("Error: use where <name>");
                    continue;
                }
                System.out.println(room.where(words[1]));
            } else if (cmd.equals("status")) {
                room.printStatus();
            } else if (cmd.equals("report")) {
                room.printReport();
            } else if (cmd.equals("exit")) {
                break;
            } else {
                System.out.println("Error: unknown command");
            }
        }

        scanner.close();
    }
}