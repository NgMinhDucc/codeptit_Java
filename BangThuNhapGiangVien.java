import java.util.*;

public class BangThuNhapGiangVien {
  public static class GV {
    String ma, ten, chucvu;
    long luong, heso, phucap, thunhap;

    public GV(String ma, String ten, long luong) {
      this.ma = ma;
      this.ten = ten;
      this.luong = luong;
      this.chucvu = ma.substring(0, 2);
      this.heso = Long.parseLong(this.ma.substring(2));
      this.phucap = phuCap();
      this.thunhap = this.luong * this.heso + this.phucap;
    }

    public long phuCap() {
      if (this.chucvu.equals("HT"))
        return 2000000;
      if (this.chucvu.equals("HP"))
        return 900000;
      return 500000;
    }

    @Override
    public String toString() {
      return String.format("%s %s %d %d %d", this.ma, this.ten, this.heso, this.phucap, this.thunhap);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt(), ht = 0, hp = 0;
    ArrayList<GV> arr = new ArrayList<>();
    while (t-- > 0) {
      String ma = sc.next();
      sc.nextLine();
      String ten = sc.nextLine();
      long luong = sc.nextLong();
      arr.add(new GV(ma, ten, luong));
    }

    for (GV x : arr) {
      if (x.ma.substring(0, 2).equals("HT")) {
        ht++;
        if (ht <= 1) System.out.println(x);
      }
      else if (x.ma.substring(0, 2).equals("HP")) {
        hp++;
        if (hp <= 2) System.out.println(x);
      }
      else {
        System.out.println(x);
      }
    }
    sc.close();
  }
}
