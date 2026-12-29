import java.util.*;

public class DanhSachKhachHang {
  public static class KH implements Comparable<KH> {
    static int i = 1;
    String ma, ten, gt, ns, dc;

    public KH(String ten, String gt, String ns, String dc) {
      this.ma = String.format("KH%03d", i++);
      this.ten = setTen(ten);
      this.gt = gt;
      this.ns = setNS(ns);
      this.dc = dc;
    }

    public String setTen(String s) {
      String[] a = s.toLowerCase().trim().split("\\s+");
      for (int i = 0; i < a.length; i++) {
        a[i] = a[i].substring(0, 1).toUpperCase() + a[i].substring(1);
      }
      return String.join(" ", a);
    }

    // public String setNS(String s) {
    //   if (s.length() == 8) {
    //     return "0" + s.substring(0, 2) + "0" + s.substring(2);
    //   }
    //   else if (s.length() == 9) {
    //     if (s.charAt(0) != '0') {
    //       return s.substring(0, 3) + "0" + s.substring(3);
    //     }
    //     return "0" + s;
    //   }
    //   return s;
    // }

    public String setNS(String s) {
      String[] a = s.trim().split("/");
      return String.format("%02d/%02d/%04d", Integer.parseInt(a[0]), Integer.parseInt(a[1]), Integer.parseInt(a[2]));
    }

    @Override
    public int compareTo(KH other) {
      if (this.ns.substring(6).compareTo(other.ns.substring(6)) == 0) {
        if (this.ns.substring(3, 5).compareTo(other.ns.substring(3, 5)) == 0) {
          return this.ns.substring(0, 2).compareTo(other.ns.substring(0, 2));
        }
        return this.ns.substring(3, 5).compareTo(other.ns.substring(3, 5));
      }
      return this.ns.substring(6).compareTo(other.ns.substring(6));
    }

    public String toString() {
      return String.format("%s %s %s %s %s", this.ma, this.ten, this.gt, this.dc, this.ns);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    sc.nextLine();
    ArrayList<KH> arr = new ArrayList<>();
    for (int i = 0; i < t; i++) {
      String ten = sc.nextLine();
      String gt = sc.next();
      String ns = sc.next();
      sc.nextLine();
      String dc = sc.nextLine();
      arr.add(new KH(ten, gt, ns, dc));
    }
    Collections.sort(arr);
    for (KH x : arr) {
      System.out.println(x);
    }
    sc.close();
  }
}//