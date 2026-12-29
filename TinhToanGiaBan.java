import java.util.*;

public class TinhToanGiaBan {
  public static class DH {
    String ma;
    long dg, sl;
    double gia;

    public DH (String ma, long dg, long sl) {
      this.ma = ma;
      this.dg = dg;
      this.sl = sl;
      this.gia = tinhGia();
    }

    public double tinhGia() {
      double tax = 0.0, ship = 0.0;
      switch (this.ma.charAt(0)) {
        case 'T': tax = .29; ship = .04; break;
        case 'C': tax = .10; ship = .03; break;
        case 'D': tax = .08; ship = .025; break;
        case 'M': tax = .02; ship = .005; break;
      }
      if (this.ma.charAt(3) == 'C') tax *= .95;
      double gia = (this.dg * this.sl * (1 + tax + ship) * 1.2) / this.sl;
      return Math.round(gia * Math.pow(10, 2)) / Math.pow(10, 2);
    }

    public String toString() {
      return String.format("%s %.2f", this.ma, this.gia);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int t = sc.nextInt();
    while (t-- > 0) {
      DH dh = new DH(sc.next(), sc.nextLong(), sc.nextLong());
      System.out.println((dh));
    }
    sc.close();
  }
}//