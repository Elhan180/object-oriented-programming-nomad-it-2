import java.util.ArrayList;
import java.util.Scanner;

public class GradesAnalysis {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> grades = new ArrayList<>();

        System.out.println("Введи оценку");

        while (true) {
            int grade = scanner.nextInt();

            if (grade < 0) {
                break;
            }

            grades.add(grade);
        }

        if (grades.isEmpty()) {
            System.out.println("Нет введённых оценок.");
            return;
        }


        int sum = 0;
        for (int g : grades) {
            sum += g;
        }

        double average = (double) sum / grades.size();


        int max = grades.get(0);
        for (int g : grades) {
            if (g > max) {
                max = g;
            }
        }


        System.out.println("Средний балл: " + average);
        System.out.println("Максимальный балл: " + max);
    }
}