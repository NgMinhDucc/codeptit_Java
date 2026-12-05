import java.util.*;

public class BangTheoDoiNhapXuatHang {
  public static class MH implements Comparable<MH> {
    String id;
    long sln, slx, dg, tien, tax;

    public MH(String id, long sln) {
      this.id = id;
      this.sln = sln;
      this.slx = setXuat(id, sln);
      this.dg = setGia(id);
      this.tien = this.slx * this.dg;
      this.tax = setTax(id, this.tien);
    }

    public long setXuat(String id, long sln) {
      if (id.charAt(0) == 'A')
        return Math.round(sln * .6f);
      return Math.round(sln * .7f);
    }

    public long setGia(String id) {
      if (id.charAt(4) == 'Y')
        return 110000;
      return 135000;
    }

    public long setTax(String id, long tien) {
      double tmp = (double) tien;
      String s = "" + id.charAt(0) + id.charAt(4);
      switch (s) {
        case "AY":
          tmp *= .08f;
          break;
        case "AN":
          tmp *= .11f;
          break;
        case "BY":
          tmp *= .17f;
          break;
        case "BN":
          tmp *= .22f;
          break;
      }
      return Math.round(tmp / 10) * 10;
    }

    @Override
    public int compareTo(MH other) {
      return -Long.compare(this.tax, other.tax);
    }

    @Override
    public String toString() {
      return String.format("%s %s %d %d %d %d", this.id, this.sln, this.slx, this.dg, this.tien, this.tax);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    ArrayList<MH> arr = new ArrayList<>();
    while (t-- > 0) {
      arr.add(new MH(sc.next(), sc.nextLong()));
    }
    Collections.sort(arr);

    String s = sc.next();
    for (MH x : arr) {
      if (String.valueOf(x.id.charAt(0)).equals(s))
        System.out.println(x);
    }
    sc.close();
  }
}
