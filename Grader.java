interface grade {
    void showgrade();
}
enum lettergrade {
    A, B, C, D, F
}

public class Grader implements grade {

    static double finalgrade = 0;
    static lettergrade result;


    static double calculategrade(double test1, double test2) {
        return (test1 + test2) / 2;
    }

    static double calculategrade(double test1, double test2, double finalExam) {
        return (test1 + test2 + finalExam) / 3;

    }

    public void showgrade() {
        System.out.println("final numerical grade: " + finalgrade);
        System.out.println("Letter grade: " + result);
    }
    public static void main(String[] args) {
        Grader student = new Grader();
        double test1 = 85;
        double test2 = 90;
        double finalexam = 95;
        finalgrade = calculategrade(test1, test2, finalexam);
        if (finalgrade >= 90) {
            result = lettergrade.A;
        } else if (finalgrade >= 80) {
            result = lettergrade.B;
        } else if (finalgrade >= 70) {
            result = lettergrade.C;
        } else if (finalgrade >= 60) {
            result = lettergrade.D;
        } else {
            result = lettergrade.F;
        }
        student.showgrade();
        double averagetests = calculategrade(test1, test2);
    }
}

