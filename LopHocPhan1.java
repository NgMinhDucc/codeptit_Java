import java.util.*;

public class LopHocPhan1 {
  public static class Lop implements Comparable<Lop> {
    String ma, ten, nhom, gv;

    public Lop(String ma, String ten, String nhom, String gv) {
      this.ma = ma;
      this.ten = ten;
      this.nhom = nhom;
      this.gv = gv;
    }

    // @Override
    // public int compareTo(Lop other) {
    //   return this.nhom.compareTo(other.nhom);
    // }

    // public String toString() {
    //   return String.format("%s %s", this.nhom, this.gv);
    // }

    @Override
    public int compareTo(Lop other) {
      if (this.ma.compareTo(other.ma) == 0) return this.nhom.compareTo(other.nhom);
      return this.ma.compareTo(other.ma);
    }

    public String toString() {
      return String.format("%s %s %s", this.ma, this.ten, this.nhom);
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    ArrayList<Lop> arr = new ArrayList<>();
    // HashMap<String, String> map = new HashMap<>();
    for (int i = 0; i < t; i++) {
      String ma = sc.next();
      sc.nextLine();
      String ten = sc.nextLine();
      String nhom = sc.next();
      sc.nextLine();
      String gv = sc.nextLine();
      arr.add(new Lop(ma, ten, nhom, gv));
      // if (map.get(arr.get(i).ma) == null) {
      //   map.put(arr.get(i).ma, arr.get(i).ten);
      // }
      // else continue;
    }
    Collections.sort(arr);

    int q = sc.nextInt();
    sc.nextLine();
    ArrayList<String> que = new ArrayList<>();
    for (int i = 0; i < q; i++) {
      // que.add(sc.next());
      que.add(sc.nextLine());
    }

    // for (String s : que) {
    //   System.out.println("Danh sach nhom lop mon " + map.get(s) + ":");
    //   for (Lop x : arr) {
    //     if (x.ma.equals(s)) System.out.println(x);
    //   }
    // }

    for (String s : que) {
      System.out.println("Danh sach cho giang vien " + s + ":");
      for (Lop x : arr) {
        if (x.gv.equals(s)) System.out.println(x);
      }
    }
    sc.close();
  }
}//