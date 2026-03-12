import java.util.*;

/* Node class for Linked List */
class Node {
    int id;
    String food;
    int quantity;
    Node next;

    Node(int id, String food, int quantity) {
        this.id = id;
        this.food = food;
        this.quantity = quantity;
        this.next = null;
    }
}

public class FeedForwardDSA {

    static Node head = null;

    static Stack<String> notifications = new Stack<>();
    static Queue<String> pickupQueue = new LinkedList<>();
    static HashMap<Integer, String> ngos = new HashMap<>();


    /* Add Donation (Linked List Insert) */
    static void addDonation(int id, String food, int quantity) {

        Node newNode = new Node(id, food, quantity);

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null)
                temp = temp.next;

            temp.next = newNode;
        }

        notifications.push("Donation Added: " + food);

        System.out.println("Donation Added Successfully!");
    }


    /* Display Donations */
    static void displayDonations() {

        if (head == null) {
            System.out.println("No Donations Available.");
            return;
        }

        Node temp = head;

        while (temp != null) {
            System.out.println("ID: " + temp.id + " Food: " + temp.food + " Quantity: " + temp.quantity);
            temp = temp.next;
        }
    }


    /* Linear Search */
    static void searchDonation(int key) {

        Node temp = head;

        while (temp != null) {

            if (temp.id == key) {
                System.out.println("Donation Found!");
                System.out.println("Food: " + temp.food + " Quantity: " + temp.quantity);
                return;
            }

            temp = temp.next;
        }

        System.out.println("Donation Not Found.");
    }


    /* Bubble Sort (Sort Quantities) */
    static void sortDonations() {

        if (head == null) {
            System.out.println("No Donations to Sort.");
            return;
        }

        List<Integer> quantities = new ArrayList<>();

        Node temp = head;

        while (temp != null) {
            quantities.add(temp.quantity);
            temp = temp.next;
        }

        int arr[] = new int[quantities.size()];

        for (int i = 0; i < arr.length; i++)
            arr[i] = quantities.get(i);

        for (int i = 0; i < arr.length - 1; i++) {

            for (int j = 0; j < arr.length - i - 1; j++) {

                if (arr[j] > arr[j + 1]) {

                    int t = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = t;
                }
            }
        }

        System.out.println("Sorted Quantities:");

        for (int x : arr)
            System.out.print(x + " ");

        System.out.println();
    }


    /* Show Stack Notification */
    static void showNotifications() {

        if (notifications.isEmpty()) {
            System.out.println("No Notifications.");
            return;
        }

        System.out.println("Latest Notification: " + notifications.peek());
    }


    /* Queue Operations */
    static void addPickup(String ngo) {

        pickupQueue.add(ngo);
        System.out.println("Pickup Request Added.");
    }

    static void processPickup() {

        if (pickupQueue.isEmpty()) {
            System.out.println("No Pickup Requests.");
        } else {
            System.out.println("Processing Pickup: " + pickupQueue.poll());
        }
    }


    /* HashMap NGO */
    static void addNGO(int id, String name) {

        ngos.put(id, name);
        System.out.println("NGO Added Successfully.");
    }

    static void searchNGO(int id) {

        if (ngos.containsKey(id))
            System.out.println("NGO Found: " + ngos.get(id));
        else
            System.out.println("NGO Not Found.");
    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== FeedForward Food Waste System =====");

            System.out.println("1. Add Donation");
            System.out.println("2. Display Donations");
            System.out.println("3. Search Donation (Linear Search)");
            System.out.println("4. Sort Quantities (Bubble Sort)");
            System.out.println("5. Show Notification (Stack)");
            System.out.println("6. Add Pickup Request (Queue)");
            System.out.println("7. Process Pickup (Queue)");
            System.out.println("8. Add NGO (HashMap)");
            System.out.println("9. Search NGO (HashMap)");
            System.out.println("0. Exit");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Enter Donation ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Food Name: ");
                    String food = sc.next();

                    System.out.print("Enter Quantity: ");
                    int q = sc.nextInt();

                    addDonation(id, food, q);
                    break;

                case 2:
                    displayDonations();
                    break;

                case 3:
                    System.out.print("Enter Donation ID to Search: ");
                    int sid = sc.nextInt();
                    searchDonation(sid);
                    break;

                case 4:
                    sortDonations();
                    break;

                case 5:
                    showNotifications();
                    break;

                case 6:
                    System.out.print("Enter NGO Name: ");
                    String ngo = sc.next();
                    addPickup(ngo);
                    break;

                case 7:
                    processPickup();
                    break;

                case 8:
                    System.out.print("Enter NGO ID: ");
                    int nid = sc.nextInt();

                    System.out.print("Enter NGO Name: ");
                    String name = sc.next();

                    addNGO(nid, name);
                    break;

                case 9:
                    System.out.print("Enter NGO ID to Search: ");
                    int searchId = sc.nextInt();
                    searchNGO(searchId);
                    break;

                case 0:
                    System.out.println("Exiting Program...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}