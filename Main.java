import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        String initialState = "A";
        String currentState = initialState;
        String binarySequence = null;

        Scanner sc = new Scanner(System.in);

        System.out.print("Please enter a ten digit binary sequence: ");
        binarySequence = sc.nextLine();

        if (!binarySequence.matches("[01]{10}")){
            System.out.println("Invalid input. Please provide a ten digit binary sequence.");
            return;
        }

        System.out.println("\n" +
            "-- State Transition (Initial State: " + initialState + ") --");

        int zeroSeen = 0;
        for (char currentDigit: binarySequence.toCharArray()) {
            if (currentDigit == '0'){
                zeroSeen++;
                if (zeroSeen == 1) currentState = "B";
                else if (zeroSeen == 2) currentState = "C";
                else if (zeroSeen == 3) currentState = "D";
                else if (zeroSeen == 4) {
                    currentState = "Accept";
                    System.out.println("Current Digit: " + currentDigit + " --> State: " + currentState);
                    break;
                }
            } else {
                zeroSeen = 0;
                currentState = "A";
            }
            System.out.println("Current Digit: " + currentDigit + " --> State: " + currentState);
        }
        String finalState = currentState;
        sc.close();
        System.out.println("-- The Final State is State: " + finalState + " --");
    }
}
