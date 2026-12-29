import java.util.*;

public class DanhSachMatHang {
  public static class MH implements Comparable<MH> {
    static int i = 1;
    String ma, ten, dv;
    long mua, ban, ln;

    public MH(String ten, String dv, long mua, long ban) {
      this.ma = String.format("MH%03d", i++);
      this.ten = ten;
      this.dv = dv;
      this.mua = mua;
      this.ban = ban;
      this.ln = ban - mua;
    }

    @Override
    public int compareTo(MH other) {
      if (Long.compare(this.ln, other.ln) == 0) return this.ma.compareTo(other.ma);
      return -Long.compare(this.ln, other.ln);
    }

    public String toString() {
      return String.format("%s %s %s %d %d %d", this.ma, this.ten, this.dv, this.mua, this.ban, this.ln);
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    ArrayList<MH> arr = new ArrayList<>();
    for (int i = 0; i < t; i++) {
      sc.nextLine();
      arr.add(new MH(sc.nextLine(), sc.next(), sc.nextLong(), sc.nextLong()));
    }
    Collections.sort(arr);
    for (MH x : arr) {
      System.out.println(x);
    }
    sc.close();
  }
}//