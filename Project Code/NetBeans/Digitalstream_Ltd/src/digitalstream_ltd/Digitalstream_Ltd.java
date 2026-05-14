package digitalstream_ltd;

import java.util.*;

public class Digitalstream_Ltd {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //----------------------------------------------------------
// ADMINS
        //----------------------------------------------------------
        Admin[] admins = {
                new Admin("232000349", "Ahmed", "0349"),
                new Admin("232000209", "David", "0209"),
                new Admin("232000247", "Osama", "0247"),
                new Admin("232000164", "Shahd", "0164")
        };

        //----------------------------------------------------------
// USERS
        //----------------------------------------------------------
        List<User> users = new ArrayList<>();
        users.add(new User("U0349", "akotb4749@gmail.com", "Ahmed"));
        users.add(new User("U0209", "david@gmail.com", "David"));
        users.add(new User("U0247", "osama@gmail.com", "Osama"));
        users.add(new User("U0164", "shahd@gmail.com", "Shahd"));

        //----------------------------------------------------------
// SINGLETON + PROXY + OBSERVER SETUP
        //----------------------------------------------------------
        RealSegmentService realService = new RealSegmentService();
        SegmentProxy proxy = new SegmentProxy(realService);

        SegmentManager manager = SegmentManager.getInstance(proxy);
        manager.registerObserver(new AssignmentLogger());

        //----------------------------------------------------------
// LOGIN
        //----------------------------------------------------------
        System.out.println("=== ADMIN LOGIN ===");
        System.out.print("Enter Admin ID: ");
        String id = sc.nextLine().trim();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine().trim();

        Admin logged = null;

        for (Admin a : admins) {
            if (a.login(id, pass)) {
                logged = a;
                break;
            }
        }

        if (logged == null) {
            System.out.println("Login Failed!");
            return;
        }

        System.out.println("Welcome, " + logged.getName() + "!");

        //----------------------------------------------------------
// MENU (WORKFLOW 2 STEPS)
        //----------------------------------------------------------
        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Create Segment");
            System.out.println("2. Search User");
            System.out.println("3. Assign User to Segment");
            System.out.println("4. Edit Segment Description");
            System.out.println("5. Exit");
            System.out.print("Choice: ");

            int c = Integer.parseInt(sc.nextLine());

            if (c == 1) {
                System.out.print("Enter Segment Code: ");
                String code = sc.nextLine().trim();

                System.out.print("Enter Description: ");
                String desc = sc.nextLine().trim();

                manager.createSegment(code, desc);
            }

            else if (c == 2) {
                System.out.print("Enter User ID or Email: ");
                String input = sc.nextLine().trim();

                User found = null;
                for (User u : users) {
                    if (u.getUserId().equals(input) || u.getEmail().equals(input)) {
                        found = u;
                        break;
                    }
                }

                if (found == null)
                    System.out.println("User Not Found.");
                else
                    System.out.println("User Found: " + found.getName());
            }

            else if (c == 3) {
                System.out.print("Enter User ID or Email: ");
                String input = sc.nextLine().trim();

                User found = null;
                for (User u : users) {
                    if (u.getUserId().equals(input) || u.getEmail().equals(input)) {
                        found = u;
                        break;
                    }
                }

                if (found == null) {
                    System.out.println("User Not Found.");
                    continue;
                }

                System.out.print("Enter Segment Code: ");
                String seg = sc.nextLine().trim();

                manager.assignUserToSegment(found, seg);
            }

            else if (c == 4) {
                System.out.print("Enter Segment Code: ");
                String seg = sc.nextLine().trim();

                System.out.print("Enter New Description: ");
                String newDesc = sc.nextLine().trim();

                manager.editSegmentDescription(seg, newDesc);
            }

            else if (c == 5) {
                System.out.println("Goodbye!");
                break;
            }
        }
    }
}
