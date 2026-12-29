import java.util.*;

public class XepHangHocSinh {
  public static class HS {
    static int i = 1;
    String ma, ten, hang;
    float tb;
    int loai;

    public HS(String ten, float tb) {
      this.ma = String.format("HS%02d", i++);
      this.ten = ten;
      this.tb = tb;

      if (tb >= 9) this.hang = "Gioi";
      else if (tb >= 7) this.hang = "Kha";
      else if (tb >= 5) this.hang = "Trung Binh";
      else this.hang = "Yeu";
    }

    @Override
    public String toString() {
      return String.format("%s %s %.1f %s %d", this.ma, this.ten, this.tb, this.hang, this.loai);
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int t = sc.nextInt();
    ArrayList<HS> arr = new ArrayList<>();
    ArrayList<Float> diem = new ArrayList<>();
    for (int i = 0; i < t; i++) {
      sc.nextLine();
      String ten = sc.nextLine();
      float tb = sc.nextFloat();
      arr.add(new HS(ten, tb));
      diem.add(tb);
    }
    
    Collections.sort(diem, Collections.reverseOrder());
    HashMap<Float, Integer> map = new HashMap<>();
    for (int i = 0; i < t; i++) {
      if (map.get(diem.get(i)) == null) map.put(diem.get(i), i + 1);
    }

    for (HS x : arr) {
      x.loai = map.get(x.tb);
      System.out.println(x);
    }
    sc.close();
  }
}