import java.util.*;

public class NhapXuatHang {
  public static class MH {
    String ma, ten;
    char loai;
    long nhap, xuat;

    public MH(String ma, String ten, char loai) {
      this.ma = ma;
      this.ten = ten;
      this.loai = loai;
    }

    public String toString() {
      return String.format("%s %s %d %d", this.ma, this.ten, this.nhap, this.xuat);
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    ArrayList<MH> arr = new ArrayList<>();
    for (int i = 0; i < t; i++) {
      String ma = sc.next();
      sc.nextLine();
      arr.add(new MH(ma, sc.nextLine(), sc.next().charAt(0)));
    }

    int q = sc.nextInt();
    for (int i = 0; i < q; i++) {
      String ma = sc.next();
      int sln = sc.nextInt(), dg = sc.nextInt(), slx = sc.nextInt();
      for (MH mh : arr) {
        if (mh.ma.equals(ma)) {
          mh.nhap = sln * dg;
          mh.xuat = slx * dg;
          switch (mh.loai) {
            case 'A': mh.xuat *= 1.08; break;
            case 'B': mh.xuat *= 1.05; break;
            case 'C': mh.xuat *= 1.02; break;
          }
          System.out.println(mh);
        }
      }
    }
    sc.close();
  }
}//