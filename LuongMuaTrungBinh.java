import java.util.*;

public class LuongMuaTrungBinh {
  public static class Tram {
    static int i = 1;
    String ma, ten, bd, kt;
    long lm;
    double tlm, ttg, lmtb;

    public Tram(String ten, String bd, String kt, long lm) {
      this.ma = String.format("T%02d", i++);
      this.ten = ten;
      this.bd = bd;
      this.kt = kt;
      this.lm = lm;
    }

    @Override
    public String toString() {
      return String.format("%s %s %.2f", this.ma, this.ten, this.lmtb);
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    ArrayList<Tram> arr = new ArrayList<>();
    for (int i = 0; i < t; i++) {
      sc.nextLine();
      String ten = sc.nextLine(), bd = sc.next(), kt = sc.next();
      long lm = sc.nextLong();
      Tram x = new Tram(ten, bd, kt, lm);

      long h = Integer.parseInt(kt.substring(0, 2)) - Integer.parseInt(bd.substring(0, 2));
      long m = Integer.parseInt(kt.substring(3)) - Integer.parseInt(bd.substring(3));
      if (m < 0) {
        m += 60;
        h -= 1;
      }
      long tg = h * 60 + m; // thoi gian 1 lan do (phut)

      if (arr.size() == 0) {
        arr.add(x);
        x.tlm = lm;
        x.ttg = tg;
      }
      else {
        boolean flag = false;
        for (int j = 0; j < arr.size(); j++) {
          if (arr.get(j).ten.equals(ten)) {
            arr.get(j).tlm += lm;
            arr.get(j).ttg += tg;
            flag = true;
            break;
          }
        }
        if (!flag) {
          arr.add(x);
          x.tlm = lm;
          x.ttg = tg;
        }
      }
    }

    for (Tram x : arr) {
      x.lmtb = Math.round(x.tlm / x.ttg * 60 * Math.pow(10, 2)) / Math.pow(10, 2);
      System.out.println(x);
    }
    sc.close();
  }
}