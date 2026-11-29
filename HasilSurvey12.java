import java.util.Scanner;
public class HasilSurvey12 {
    public static void main (String args[]) {
        Scanner sc = new Scanner(System.in);
        int[][] survey = new int[10][6];

        for (int i = 0; i < survey.length; i++) {
            for (int j = 0; j < survey[i].length; j++) {
                System.out.print("Responden " + (i + 1) + ", pertanyaan " + (j + 1) + ": ");
                survey[i][j] = sc.nextInt();
            }
        }
        sc.close();
    }
}