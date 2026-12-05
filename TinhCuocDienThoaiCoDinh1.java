import java.util.*;

/**
 * TinhCuocDienThoaiCoDinh1
 */
public class TinhCuocDienThoaiCoDinh1 {
  public static class TP {
    String id, ten;
    double gia;

    public TP(String id, String ten, double gia) {
      this.id = id;
      this.ten = ten;
      this.gia = gia;
    }
  }

  public static class CG {
    String tb, bd, kt, tp;
    double tg, giaCuoc;

    public CG(String tb, String bd, String kt) {
      this.tb = tb;
      this.bd = bd;
      this.kt = kt;

      double t1 = Double.parseDouble(bd.substring(0, 2)) * 60.f + Double.parseDouble((bd.substring(3)));
      double t2 = Double.parseDouble(kt.substring(0, 2)) * 60.f + Double.parseDouble((kt.substring(3)));
      this.tg = t2 - t1;
    }

    public void setTP(String ten) {
      this.tp = ten;
    }
  }

  public static class CuocGoi implements Comparable<CuocGoi> {
    String s1, s2;
    double l1, l2;

    public CuocGoi(String s1, String s2, double l1, double l2) {
      this.s1 = s1;
      this.s2 = s2;
      this.l1 = l1;
      this.l2 = l2;
    }

    @Override 
    public int compareTo(CuocGoi o) {
      return -Double.compare(this.l2, o.l2);
    }

    @Override 
    public String toString() {
      return String.format("%s %s %d %d", this.s1, this.s2, (long) this.l1, (long) this.l2);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int t = sc.nextInt();
    ArrayList<TP> tp = new ArrayList<>();
    while (t-- > 0) {
      String id = sc.next();
      sc.nextLine();
      tp.add(new TP(id, sc.nextLine(), sc.nextDouble()));
    }

    int n = sc.nextInt();
    ArrayList<CG> cg = new ArrayList<>();
    while (n-- > 0) {
      cg.add(new CG(sc.next(), sc.next(), sc.next()));
    }

    ArrayList<CuocGoi> arr = new ArrayList<>();
    for (CG x : cg) {
      char c = x.tb.charAt(0);
      if (c != '0') {
        x.setTP("Noi mang");
        x.giaCuoc = 800.f * Math.ceil(x.tg / 3);
        arr.add(new CuocGoi(x.tb, "Noi mang", (long) Math.ceil(x.tg / 3), x.giaCuoc));
      } else {
        String ma = x.tb.substring(1, 3);
        for (TP y : tp) {
          if (y.id.equals(ma)) {
            x.setTP(y.ten);
            x.giaCuoc = y.gia * x.tg;
            arr.add(new CuocGoi(x.tb, x.tp, (long) Math.ceil(x.tg), x.giaCuoc));
          }
        }
      }
    }
    Collections.sort(arr);
    for (CuocGoi x : arr) {
      System.out.println(x);
    }

    sc.close();
  }
}
