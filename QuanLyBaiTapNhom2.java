import java.util.*;

public class QuanLyBaiTapNhom2 {
  public static class SV implements Comparable<SV> {
    String ma, ten, sdt, bt;
    int nhom;

    public SV(String ma, String ten, String sdt, int nhom) {
      this.ma = ma;
      this.ten = ten;
      this.sdt = sdt;
      this.nhom = nhom;
    }

    @Override
    public int compareTo(SV other) {
      return this.ma.compareTo(other.ma);
    }

    @Override
    public String toString() {
      return String.format("%s %s %s %d %s", this.ma, this.ten, this.sdt, this.nhom, this.bt);
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt(), m = sc.nextInt();
    ArrayList<SV> arr = new ArrayList<>();
    for (int i = 0; i < n; i++) {
      String ma = sc.next();
      sc.nextLine();
      arr.add(new SV(ma, sc.nextLine(), sc.next(), sc.nextInt()));
    }
    Collections.sort(arr);

    sc.nextLine();
    HashMap<Integer, String> map = new HashMap<>();
    for (int i = 0; i < m; i++) {
      map.put(i + 1, sc.nextLine());
    }

    for (SV x : arr) {
      x.bt = map.get(x.nhom);
      System.out.println(x);
    }

    sc.close();
  }
}