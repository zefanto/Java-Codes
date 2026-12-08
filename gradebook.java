public class gradebook {
    public static void main(String[] args) {


        int[][] grades = {
                {90, 85, 88},
                {78, 92, 85},
                {95, 89, 91}
        };
        System.out.println("===== STUDENT GRADEBOOK ======");
        for (int i = 0; i < grades.length; i++) {
            int total = 0;
            System.out.println("Student " + (i + 1) + ":");
            for (int j = 0; j < grades[i].length; j++) {
                System.out.print(grades[i][j] + " ");
                total += grades[i][j];

            }
            double average = (double) total / grades[i].length;

            System.out.printf("\nAverage: %.2f%n", average);
            System.out.println();

        }
    }
}

