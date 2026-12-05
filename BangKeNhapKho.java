import java.util.*;

public class BangKeNhapKho {
  public static class MH implements Comparable<MH> {
    public static HashMap<String, Integer> map = new HashMap<>();
    String id, ten;
    long sl, dg, ck, tt;

    public MH(String ten, long sl, long dg) {
      String[] words = ten.toUpperCase().split("\\s+");
      String s = "" + words[0].charAt(0) + words[1].charAt(0);
      if (map.get(s) == null) {
        map.put(s, 1);
      } else {
        map.put(s, map.get(s) + 1);
      }
      this.id = String.format("%s%02d", s, map.get(s));
      this.ten = ten;
      this.sl = sl;
      this.dg = dg;
      this.ck = setCK(dg, sl);
      this.tt = sl * dg - this.ck;
    }

    public long setCK(long dg, long sl) {
      long tong = dg * sl;
      if (sl > 10)
        return tong / 20;
      if (sl >= 8)
        return tong / 50;
      if (sl >= 5)
        return tong / 100;
      return 0;
    }

    @Override
    public int compareTo(MH other) {
      return -Long.compare(this.ck, other.ck);
    }

    @Override
    public String toString() {
      return String.format("%s %s %d %d", this.id, this.ten, this.ck, this.tt);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    ArrayList<MH> arr = new ArrayList<>();
    while (t-- > 0) {
      sc.nextLine();
      arr.add(new MH(sc.nextLine(), sc.nextLong(), sc.nextLong()));
    }
    Collections.sort(arr);
    for (MH x : arr) {
      System.out.println(x);
    }
    sc.close();
  }
}
