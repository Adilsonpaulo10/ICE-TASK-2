public class Main {
    public static void main(String[] args) {

        String[] month = {"JAN", "FEB", "MAR", "APR", "MAY", "JUNE"};
        String[] rooms = {"Bathroom", "Kitchen", "Garden"};
        int[][] numbers = {
                {8, 2, 5},
                {7, 4, 5},
                {5, 5, 2},
                {2, 2, 3},
                {7, 7, 9},
                {7, 8, 5}
        };

        System.out.println("***************************************************************");
        System.out.println("                       HOME MAKEOVER REPORT                    ");
        System.out.println("***************************************************************");

        // Print header row
        System.out.print("Month\t");
        for (String room : rooms) {
            System.out.print(room + "\t");
        }
        System.out.println("Total\tStars");
        System.out.println("***************************************************************");

        // Print data and calculate totals
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(month[i] + "\t\t");
            int monthlyTotal = 0;
            for (int j = 0; j < numbers[i].length; j++) {
                System.out.print(numbers[i][j] + "\t\t");
                monthlyTotal += numbers[i][j];
            }

            // Display total and stars
            System.out.print(monthlyTotal + "\t");
            if (monthlyTotal >= 15) {
                System.out.print("★★★");
            }
            System.out.println(); // Move to next line
        }

        System.out.println("***************************************************************");
    }
}
