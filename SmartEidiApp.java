import java.util.Scanner;

// Encapsulated class
class EidiManager {
    private String name;
    private String fatherName;
    private double totalEidi;

    // Constructor
    public EidiManager(String name, String fatherName)
    {
        this.name = name;
        this.fatherName = fatherName;
    }

    // Setter for Eidi
    public void setTotalEidi(double totalEidi)
    {
        this.totalEidi = totalEidi;
    }

    // Methods
    public void spend(double amount)
    {
        if (amount <= totalEidi)
        {
            totalEidi -= amount;
            System.out.println("Spent: " + amount + " | Remaining: " + totalEidi);
        }
        else
        {
            System.out.println("Not enough balance!");
        }
    }

    public void give(double amount)
    {
        if (amount <= totalEidi)
        {
            totalEidi -= amount;
            System.out.println("Given: " + amount + " | Remaining: " + totalEidi);
        }
        else
        {
            System.out.println("Not enough balance!");
        }
    }

    public void save(double amount)
    {
        if (amount <= totalEidi)
        {
            totalEidi -= amount;
            System.out.println("Saved: " + amount + " | Remaining: " + totalEidi);
        }
        else
        {
            System.out.println("Not enough balance!");
        }
    }

    public void showBalance()
    {
        System.out.println("Current Balance: " + totalEidi);
    }

    public void showDetails()
    {
        System.out.println("\n--- USER DETAILS ---");
        System.out.println("Name: " + name);
        System.out.println("Father Name: " + fatherName);
    }
}

// Main class
public class SmartEidiApp
{

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws InterruptedException {

        System.out.println("Enter Your Name:");
        String name = sc.nextLine();

        System.out.println("Enter Father Name:");
        String father = sc.nextLine();

        EidiManager user = new EidiManager(name, father);

        user.showDetails();

        showEidMenu();
        handleEidChoice();

        double eidi = getValidDouble("\nEnter your total Eidi: ");
        user.setTotalEidi(eidi);

        manageEidi(user);

        System.out.println("\n✨ Eid Mubarak! Program Ended ✨");
    }

    // Show menu
    public static void showEidMenu() throws InterruptedException {
        System.out.println("\n--- EID ACTIVITIES ---");
        String[] plans = {
                "Go Out", "Sleep", "Visit Relatives", "Collect Eidi", "Give Eidi",
                "Eat Biryani", "Wear Clothes", "Take Pictures", "Hangout",
                "Watch Movies", "Go to Prayer", "Cooking", "Play Games",
                "Travel", "Eat Sweets"
        };

        for (int i = 0; i < plans.length; i++) {
            System.out.println((i + 1) + ". " + plans[i]);
            Thread.sleep(150);
        }
    }

    // Handle choice
    public static void handleEidChoice() {
        System.out.println("\nChoose activity:");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.println("You selected option " + choice + " 🎉");
    }

    // Eidi management loop
    public static void manageEidi(EidiManager user) {

        boolean running = true;

        while (running) {
            System.out.println("\n--- EIDI MENU ---");
            System.out.println("1. Spend");
            System.out.println("2. Give");
            System.out.println("3. Save");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    user.spend(getValidDouble("Enter amount to spend: "));
                    break;
                case 2:
                    user.give(getValidDouble("Enter amount to give: "));
                    break;
                case 3:
                    user.save(getValidDouble("Enter amount to save: "));
                    break;
                case 4:
                    user.showBalance();
                    break;
                case 5:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Input validation method
    public static double getValidDouble(String message) {
        double value;
        while (true) {
            try {
                System.out.println(message);
                value = sc.nextDouble();
                return value;
            } catch (Exception e) {
                System.out.println("Invalid input! Try again.");
                sc.nextLine();
            }
        }
    }
}
