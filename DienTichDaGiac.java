import java.util.*;

public class DienTichDaGiac {
  // public static class DG {
  //   int x, y;
  //
  //   public DG(itn x, int y) {
  //     this.x = x;
  //     this.y = y;
  //   }
  // }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int t = sc.nextInt();
    while (t-- > 0) {
      int n = sc.nextInt();
      int[] x = new int[n];
      int[] y = new int[n];
      for (int i = 0; i < n; i++) {
        x[i] = sc.nextInt();
        y[i] = sc.nextInt();
      }

      long tong = 0;
      for (int i = 0; i < n - 1; i++) {
        tong += x[i] * y[i + 1] - x[i + 1] * y[i];
      }
      tong += x[n - 1] * y[0] - x[0] * y[n - 1];
      System.out.printf("%.3f\n", (double) tong / 2.f);
    }

    sc.close();
  }
}
