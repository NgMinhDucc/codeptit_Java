import java.util.*;
import java.io.*;

public class TinhGioChuan {
  public static class Mon {
    String ma, ten;

    public Mon(String ma, String ten) {
      this.ma = ma;
      this.ten = ten;
    }
  }

  public static class GV {
    String ma, ten;
    float tong;

    public GV(String ma, String ten) {
      this.ma = ma;
      this.ten = ten;
    }

    @Override
    public String toString() {
      return String.format("%s %.2f", this.ten, this.tong);
    }
  }
  public static void main(String[] args) throws IOException, FileNotFoundException {
    Scanner sc1 = new Scanner(new File("MONHOC.in"));
    Scanner sc2 = new Scanner(new File("GIANGVIEN.in"));
    Scanner sc3 = new Scanner(new File("GIOCHUAN.in"));

    int n = sc1.nextInt();
    sc1.nextLine();
    HashMap<String, Mon> mon = new HashMap<>();
    for (int i = 0; i < n; i++) {
      String line = sc1.nextLine();
      mon.put(line.substring(0,7), new Mon(line.substring(0,7), line.substring(8)));
    }

    int m = sc2.nextInt();
    sc2.nextLine();
    LinkedHashMap<String, GV> gv = new LinkedHashMap<>();
    for (int i = 0; i < m; i++) {
      String line = sc2.nextLine();
      gv.put(line.substring(0,4), new GV(line.substring(0,4), line.substring(5)));
    }

    int p = sc3.nextInt();
    for (int i = 0; i < p; i++) {
      String mgv = sc3.next(), mm = sc3.next();
      float gio = sc3.nextFloat();
      if (mgv.equals(gv.get(mgv).ma) && mm.equals(mon.get(mm).ma)) {
        gv.get(mgv).tong += gio;
      }
    }

    for (String x : gv.keySet()) {
      System.out.println(gv.get(x));
    }

    sc1.close();
    sc2.close();
    sc3.close();
  }
}