import java.util.*;

public class DiemDanh1 {
  public static class SV {
    String ma, ten, lop, note;
    int cc;

    public SV(String ma, String ten, String lop) {
      this.ma = ma;
      this.ten = ten;
      this.lop = lop;
    }

    public int tinhDiem(String dd) {
      int diem = 10;
      for (int i = 0; i < 10; i++) {
        if (dd.charAt(i) == 'm') diem -= 1;
        else if (dd.charAt(i) == 'v') diem -= 2;
      }
      return diem;
    }

    public String setNote() {
      if (this.cc <= 0) {
        this.cc = 0;
        return "KDDK";
      }
      return "";
    }

    public String toString() {
      return String.format("%s %s %s %d %s", this.ma, this.ten, this.lop, this.cc, this.note);
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    ArrayList<SV> arr = new ArrayList<>();
    for (int i = 0; i < t; i++) {
      String ma = sc.next();
      sc.nextLine();
      arr.add(new SV(ma, sc.nextLine(), sc.next()));
    }
    HashMap<String, String> map = new HashMap<>();
    for (int i = 0; i < t; i++) {
      map.put(sc.next(), sc.next());
    }
    sc.nextLine();
    String lop = sc.nextLine();

    for (SV sv : arr) {
      for (String s : map.keySet()) {
        if (sv.ma.equals(s)) {
          sv.cc = sv.tinhDiem(map.get(s));
          sv.note = sv.setNote();
        }
      }
      if (sv.lop.equals(lop)) System.out.println(sv);
    }
    sc.close();
  }
}//