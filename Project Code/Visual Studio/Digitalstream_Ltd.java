package digitalstream_Ltd;

import java.util.*;

public class Digitalstream_Ltd {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //----------------------------------------------------------
        // ADMINS
        //----------------------------------------------------------
        Admin[] admins = {
                new Admin("A1001", "Ahmed", "0349"),
                new Admin("A1002", "David", "0209"),
                new Admin("A1003", "Osama", "0247")
        };

        //----------------------------------------------------------
        // USERS
        //----------------------------------------------------------
        List<User> users = new ArrayList<>();
        users.add(new User("U200349", "ahmed@mail.com", "Ahmed"));
        users.add(new User("U200209", "david@mail.com", "David"));
        users.add(new User("U200247", "osama@mail.com", "Osama"));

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
                System.out.print("Enter User ID: ");
                String uid = sc.nextLine().trim();

                User found = null;
                for (User u : users)
                    if (u.getUserId().equals(uid))
                        found = u;

                if (found == null)
                    System.out.println("User Not Found.");
                else
                    System.out.println("User Found: " + found.getName());
            }

            else if (c == 3) {
                System.out.print("Enter User ID: ");
                String uid = sc.nextLine().trim();

                User found = null;
                for (User u : users)
                    if (u.getUserId().equals(uid))
                        found = u;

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
