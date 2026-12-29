import java.util.*;

public class QuanLyBaiTapNhom1 {
  public static class SV {
    String ma, ten, sdt;
    int nhom;

    public SV(String ma, String ten, String sdt, int nhom) {
      this.ma = ma;
      this.ten = ten;
      this.sdt = sdt;
      this.nhom = nhom;
    }

    @Override
    public String toString() {
      return String.format("%s %s %s", this.ma, this.ten, this.sdt);
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt(), m = sc.nextInt();
    ArrayList<SV> arr = new ArrayList<>();
    for (int i = 0; i < n; i++) {
      String ma = sc.next();
      sc.nextLine();
      String ten = sc.nextLine(), sdt = sc.next();
      int nhom = sc.nextInt();
      arr.add(new SV(ma, ten, sdt, nhom));
    }

    sc.nextLine();
    HashMap<Integer, String> map = new HashMap<>();
    for (int i = 0; i < m; i++) {
      map.put(i + 1, sc.nextLine());
    }

    int q = sc.nextInt();
    ArrayList<Integer> que = new ArrayList<>();
    for (int i = 0; i < q; i++) {
      que.add(sc.nextInt());
    }

    for (Integer i : que) {
      System.out.println("DANH SACH NHOM " + i + ":");
      for (SV x : arr) {
        if (x.nhom == i) {
          System.out.println(x);
        }
      }
      System.out.println("Bai tap dang ky: " + map.get(i));
    }

    sc.close();
  }
}