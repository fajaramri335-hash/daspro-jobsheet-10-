import java.util.Scanner;

public class AnalisisSurvei {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] data = new int[10][6];

        for (int i = 0; i < 10; i++) {
            System.out.println("Responden " + (i + 1));
            for (int j = 0; j < 6; j++) {
                System.out.print("Pertanyaan " + (j + 1) + " (1-5): ");
                data[i][j] = sc.nextInt();
            }
        }

        System.out.println("\n--- Rata-rata Responden ---");
        for (int i = 0; i < 10; i++) {
            int jumlah = 0;
            for (int j = 0; j < 6; j++) {
                jumlah += data[i][j];
            }
            double rata = (double) jumlah / 6;
            System.out.println("Responden " + (i + 1) + ": " + rata);
        }

        System.out.println("\n--- Rata-rata Pertanyaan ---");
        for (int j = 0; j < 6; j++) {
            int jumlah = 0;
            for (int i = 0; i < 10; i++) {
                jumlah += data[i][j];
            }
            double rata = (double) jumlah / 10;
            System.out.println("Pertanyaan " + (j + 1) + ": " + rata);
        }

        sc.close();
    }
}