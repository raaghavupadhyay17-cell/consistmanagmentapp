import java.util.ArrayList;
import java.util.List;
class Bogie {
    private String bogieId;

    public Bogie(String bogieId) {
        this.bogieId = bogieId;
    }

    public String getBogieId() {
        return bogieId;
    }

    @Override
    public String toString() {
        return bogieId;
    }
}

class Train {
    private List<Bogie> bogies;

    public Train() {

        bogies = new ArrayList<>();
    }

    public void addBogie(Bogie bogie) {
        bogies.add(bogie);
    }


    public int getBogieCount() {
        return bogies.size();
    }

    public void displaySummary() {
        System.out.println("===== Train Consist Summary =====");
        System.out.println("Total Bogies: " + getBogieCount());

        if (bogies.isEmpty()) {
            System.out.println("Train is currently empty.");
        } else {
            System.out.print("Bogies: ");
            for (Bogie b : bogies) {
                System.out.print(b + " ");
            }
            System.out.println();
        }
    }
}

// MAIN CLASS
public class ConsistManagmentApp {

    public static void main(String[] args) {

        // Step 1: Create empty train
        Train train = new Train();

        // Step 2: Dummy initialization (sample bogies)
        train.addBogie(new Bogie("B1"));
        train.addBogie(new Bogie("B2"));
        train.addBogie(new Bogie("B3"));

        // Step 3: Display initial bogie count
        System.out.println("Initial Bogie Count: " + train.getBogieCount());

        // Step 4: Display current train state
        train.displaySummary();
    }
}
