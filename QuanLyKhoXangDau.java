import java.util.*;

public class QuanLyKhoXangDau {
  public static class DH implements Comparable<DH> {
    String id, hang;
    long sl, dg, tax, tt;

    public DH(String id, long sl) {
      this.id = id;
      this.sl = sl;
      this.hang = setHang(id);
      this.dg = setGia(id);
      this.tax = setTax(id);
      this.tt = this.sl * this.dg + this.tax;
    }

    public String setHang(String id) {
      String ma = id.substring(3);
      switch (ma) {
        case "BP":
          return "British Petro";
        case "ES":
          return "Esso";
        case "SH":
          return "Shell";
        case "CA":
          return "Castrol";
        case "MO":
          return "Mobil";
      }
      return "Trong Nuoc";
    }

    public long setGia(String id) {
      char c = id.charAt(0);
      switch (c) {
        case 'X':
          return 128000;
        case 'D':
          return 11200;
      }
      return 9700;
    }

    public long setTax(String id) {
      char c = id.charAt(0);
      if (!id.substring(3).equals("TN")) {
        switch (c) {
          case 'X':
            return this.sl * this.dg * 3 / 100;
          case 'D':
            return this.sl * this.dg * 7 / 200;
          case 'N':
            return this.sl * this.dg / 50;
        }
      }
      return 0;
    }

    @Override
    public int compareTo(DH other) {
      return -Long.compare(this.tt, other.tt);
    }

    @Override
    public String toString() {
      return String.format("%s %s %d %d %d", this.id, this.hang, this.dg, this.tax, this.tt);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    ArrayList<DH> arr = new ArrayList<>();
    sc.nextLine();
    while (t-- > 0) {
      String ip = sc.nextLine();
      String id = ip.substring(0, 5);
      long sl = Long.parseLong(ip.substring(6));
      arr.add(new DH(id, sl));
    }
    Collections.sort(arr);
    for (DH x : arr) {
      System.out.println(x);
    }
    sc.close();
  }
}
