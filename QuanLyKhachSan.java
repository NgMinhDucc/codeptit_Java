import java.util.*;
import java.io.*;
import java.time.*;
import java.time.format.*;

public class QuanLyKhachSan {
  public static class KS {
    String loai, ten;
    long dg;
    double pv;

    public KS(String loai, String ten, long dg, double pv) {
      this.loai = loai;
      this.ten = ten;
      this.dg = dg;
      this.pv = pv;
    }
  }

  public static class KH implements Comparable<KH> {
    static int i = 1;
    String ma, ten, mp;
    LocalDate den, di;
    long day;
    double tien;
    
    public KH(String ten, String mp, String den, String di) {
      this.ma = String.format("KH%02d", i++);
      this.ten = ten;
      this.mp = mp;
      DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
      this.den = LocalDate.parse(den, fmt);
      this.di = LocalDate.parse(di, fmt);
      long d = Math.abs(this.di.toEpochDay() - this.den.toEpochDay());
      // if (d == 0) d += 1;
      this.day = d;
    }

    @Override
    public int compareTo(KH other) {
      return -Long.compare(this.day, other.day);
    }

    @Override
    public String toString() {
      return String.format("%s %s %s %d %.2f", this.ma, this.ten, this.mp, this.day, this.tien);
    }
  }
  public static void main(String[] args) throws IOException, FileNotFoundException {
    Scanner sc = new Scanner(new File("DATA.in")).useLocale(Locale.getDefault());

    int n = sc.nextInt();
    LinkedHashMap<String, KS> ks = new LinkedHashMap<>();
    for (int i = 0; i < n; i++) {
      String ma = sc.next();
      ks.put(ma, new KS(ma, sc.next(), sc.nextLong(), sc.nextDouble()));
    }

    int m = sc.nextInt();
    ArrayList<KH> kh = new ArrayList<>();
    for (int i = 0; i < m; i++) {
      sc.nextLine();
      KH x = new KH(sc.nextLine(), sc.next(), sc.next(), sc.next());
      String id = x.mp.substring(2,3);
      
      KS k = ks.get(id);
      double gia = .0, gg = .0;
      if (x.day == 0) gia = k.dg;
      else gia = x.day * k.dg;

      if (x.day > 30) gg = .06;
      else if (x.day >= 20) gg = .04;
      else if (x.day >= 10) gg = .02;
      x.tien = gia * (1 - gg) * (1 + k.pv);
      kh.add(x);
    }
    Collections.sort(kh);

    for (KH x : kh) {
      System.out.println(x);
    }

    sc.close();
  }
}