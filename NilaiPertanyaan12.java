import java.util.Scanner;
public class NilaiPertanyaan12 {
    public static void main (String args[]) {
        Scanner sc = new Scanner(System.in);
        int[][] survey = new int[10][6];

        for (int i = 0; i < survey.length; i++) {
            for (int j = 0; j < survey[i].length; j++) {
                System.out.print("Responden " + (i + 1) + ", pertanyaan " + (j + 1) + ": ");
                survey[i][j] = sc.nextInt();
            }
        }

        for (int j = 0; j < survey[0].length; j++) {
            int total = 0;
            for (int i = 0; i < survey.length; i++) {
                total += survey[i][j];
            }
            double rata2 = (double) total / survey.length;
            System.out.println("\n====================================");
            System.out.println("Rata-rata pertanyaan " + (j + 1) + ": " + rata2);
        }
        sc.close();
    }
}