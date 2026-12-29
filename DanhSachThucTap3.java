import java.util.*;
import java.io.*;

public class DanhSachThucTap3 {
  public static class SV {
    String ma, ten, lop, mail;

    public SV(String ma, String ten, String lop, String mail) {
      this.ma = ma;
      this.ten = ten;
      this.lop = lop;
      this.mail = mail;
    }

    @Override
    public String toString() {
      return String.format("%s %s %s", this.ma, this.ten, this.lop);
    }
  }

  public static class DN {
    String ma, ten;
    int sl;
    ArrayList<SV> arr;

    public DN(String ma, String ten, int sl) {
      this.ma = ma;
      this.ten = ten;
      this.sl = sl;
      this.arr = new ArrayList<>();
    }
  }

  public static class TT implements Comparable<TT> {
    String msv, mdn, ten, lop;

    public TT(String msv, String mdn) {
      this.msv = msv;
      this.mdn = mdn;
    }

    @Override
    public int compareTo(TT other) {
      return this.msv.compareTo(other.msv);
    }
  }

  public static String chuanhoa(String s) {
    String[] w = s.toLowerCase().trim().split("\\s+");
    for (int i = 0; i < w.length; i++) {
      w[i] = w[i].substring(0, 1).toUpperCase() + w[i].substring(1);
    }
    return String.join(" ", w);
  }
  public static void main(String[] args) throws IOException, FileNotFoundException {
    File sv = new File("SINHVIEN.in"), dn = new File("DN.in"), tt = new File("THUCTAP.in");
    Scanner sc1 = new Scanner(sv), sc2 = new Scanner(dn), sc3 = new Scanner(tt);

    HashMap<String, SV> stu = new HashMap<>();
    int n = Integer.parseInt(sc1.next());
    for (int i = 0; i < n; i++) {
      String ma = sc1.next();
      sc1.nextLine();
      stu.put(ma, new SV(ma, chuanhoa(sc1.nextLine()), sc1.next(), sc1.next()));
    }

    HashMap<String, DN> com = new HashMap<>();
    int m = Integer.parseInt(sc2.next());
    for (int i = 0; i < m; i++) {
      String ma = sc2.next();
      sc2.nextLine();
      com.put(ma, new DN(ma, sc2.nextLine(), Integer.parseInt(sc2.next())));
    }

    ArrayList<TT> intern = new ArrayList<>();
    int p = Integer.parseInt(sc3.next());
    for (int i = 0; i < p; i++) {
      intern.add(new TT(sc3.next(), sc3.next()));
    }
    Collections.sort(intern);

    int q = Integer.parseInt(sc3.next());
    ArrayList<String> que = new ArrayList<>();
    for (int i = 0; i < q; i++) {
      que.add(sc3.next());
    }

    for (TT x : intern) {
      if (com.get(x.mdn).arr.size() < com.get(x.mdn).sl) {
        com.get(x.mdn).arr.add(stu.get(x.msv));
      }
    }

    for (String s : que) {
      System.out.println("DANH SACH THUC TAP TAI " + com.get(s).ten + ":");
      for (SV x : com.get(s).arr) {
        System.out.println(x);
      }
    }

    sc1.close(); sc2.close(); sc3.close();
  }
}