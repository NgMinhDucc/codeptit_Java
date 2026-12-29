import java.util.*;
import java.io.*;

public class BangDiemTheoLop {
  public static class SV {
    String ma, ten, lop, mail;

    public SV(String ma, String ten, String lop, String mail) {
      this.ma = ma;
      String[] w = ten.toLowerCase().trim().split("\\s+");
      for (int i = 0; i < w.length; i++) {
        w[i] = w[i].substring(0,1).toUpperCase() + w[i].substring(1);
      }
      this.ten = String.join(" ", w);
      this.lop = lop;
      this.mail = mail;
    }
  }

  public static class Mon {
    String ma, ten, tin;

    public Mon(String ma, String ten, String tin) {
      this.ma = ma;
      this.ten = ten;
      this.tin = tin;
    }
  }

  public static class BD implements Comparable<BD> {
    String msv, mm, tsv, lop, tm;
    float diem;

    public BD(String msv, String mm, float diem) {
      this.msv = msv;
      this.mm = mm;
      this.diem = diem;
    }

    @Override
    public int compareTo(BD other) {
      if (this.mm.compareTo(other.mm) == 0) return this.msv.compareTo(other.msv);
      return this.mm.compareTo(other.mm);
    }

    @Override
    public String toString() {
      return this.msv + " " +
            this.tsv + " " +
            this.mm + " " +
            this.tm + " " +
            (this.diem == (int) this.diem ? (int) this.diem : String.format("%.1f", this.diem));
    }
  }
  public static void main(String[] args) throws IOException, FileNotFoundException {
    Scanner sc1 = new Scanner(new File("SINHVIEN.in"));
    Scanner sc2 = new Scanner(new File("MONHOC.in"));
    Scanner sc3 = new Scanner(new File("BANGDIEM.in"));

    int n = sc1.nextInt();
    LinkedHashMap<String, SV> sv = new LinkedHashMap<>();
    for (int i = 0; i < n; i++) {
      String ma = sc1.next();
      sc1.nextLine();
      sv.put(ma, new SV(ma, sc1.nextLine(), sc1.next(), sc1.next()));
    }

    int m = sc2.nextInt();
    LinkedHashMap<String, Mon> mon = new LinkedHashMap<>();
    for (int i = 0; i < m; i++) {
      String ma = sc2.next();
      sc2.nextLine();
      mon.put(ma, new Mon(ma, sc2.nextLine(), sc2.next()));
    }

    int p = sc3.nextInt();
    ArrayList<BD> bd = new ArrayList<>();
    for (int i = 0; i < p; i++) {
      BD b = new BD(sc3.next(), sc3.next(), sc3.nextFloat());
      b.tsv = sv.get(b.msv).ten;
      b.lop = sv.get(b.msv).lop;
      b.tm = mon.get(b.mm).ten;
      bd.add(b);
    }
    Collections.sort(bd);

    int q = sc3.nextInt();
    for (int i = 0; i < q; i++) {
      String que = sc3.next();
      System.out.println("BANG DIEM lop " + que + ":");
      for (BD x : bd) {
        if (x.lop.equals(que)) {
          System.out.println(x);
        }
      }
    }

    sc1.close();
    sc2.close();
    sc3.close();
  }
}