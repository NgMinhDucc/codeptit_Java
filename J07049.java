import java.util.*;
import java.io.*;
import java.time.*;
import java.time.format.*;

public class J07049 {
  public static class SP {
    String ma, ten;
    long gia, thang;

    public SP(String ma, String ten, long gia, long thang) {
      this.ma = ma;
      this.ten = ten;
      this.gia = gia;
      this.thang = thang;
    }
  }

  public static class KH implements Comparable<KH> {
    static int i = 1;
    static DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    String ma, ten, dc, msp;
    long sl, tong;
    LocalDate nm, nhh;

    public KH(String ten, String dc, String msp, long sl, String nm) {
      this.ma = String.format("KH%02d", i++);
      this.ten = ten;
      this.dc = dc;
      this.msp = msp;
      this.sl = sl;
      this.nm = LocalDate.parse(nm, fmt);
    }

    public long setTong(long gia) {
      return this.sl * gia;
    }

    public LocalDate setNHH(long thang) {
      return this.nm.plusMonths(thang);
    }

    @Override
    public int compareTo(KH other) {
      if (this.nhh.compareTo(other.nhh) == 0)
        return this.ma.compareTo(other.ma);
      return this.nhh.compareTo(other.nhh);
    }

    @Override
    public String toString() {
      return String.format("%s %s %s %s %d %s", this.ma, this.ten, this.dc, this.msp, this.tong, this.nhh.format(fmt));
    }
  }
  public static void main(String[] args) throws IOException, FileNotFoundException{
    Scanner sc = new Scanner(new File("MUAHANG.in"));

    int n = sc.nextInt();
    LinkedHashMap<String, SP> sp = new LinkedHashMap<>();
    for (int i = 0; i < n; i++) {
      String ma = sc.next();
      sc.nextLine();
      String ten = sc.nextLine();
      long gia = sc.nextLong(), thang = sc.nextLong();
      sp.put(ma, new SP(ma, ten, gia, thang));
    }

    int m = sc.nextInt();
    ArrayList<KH> kh = new ArrayList<>();
    for (int i = 0; i < m; i++) {
      sc.nextLine();
      String ten = sc.nextLine(), dc = sc.nextLine(), msp = sc.next();
      long sl = sc.nextLong();
      String nm = sc.next();

      KH k = new KH(ten, dc, msp, sl, nm);
      k.tong = k.setTong(sp.get(k.msp).gia);
      k.nhh = k.setNHH(sp.get(k.msp).thang);
      kh.add(k);
    }
    Collections.sort(kh);
    for (KH x : kh) {
      System.out.println(x);
    }

    sc.close();
  }
}