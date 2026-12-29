import java.util.*;

public class TinhLuong {
  static int[][] mt = {
    {10, 12, 14, 20},
    {10, 11, 13, 16},
    {9, 10, 12, 14},
    {8, 9, 11, 13}
  };

  public static class Ban {
    String ma, ban;

    public Ban(String ma, String ban) {
      this.ma = ma;
      this.ban = ban;
    }

    public String getBan() {
      return this.ban;
    }
  }

  public static class NV {
    String ma, ten, ban;
    long base, day, luong;

    public NV(String ma, String ten, long base, long day) {
      this.ma = ma;
      this.ten = ten;
      this.base = base;
      this.day = day;
      this.luong = tinhLuong();
    }

    public long tinhLuong() {
      char c = this.ma.charAt(0);
      int y = Integer.parseInt(this.ma.substring(1, 3));
      long l = this.base * this.day;
      if (y > 16) return l * mt[c - 'A'][3];
      else if (y >= 9 && y <= 15) return l * mt[c - 'A'][2];
      else if (y >= 4) return l * mt[c - 'A'][1];
      return l * mt[c - 'A'][0];
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int t = sc.nextInt();
    // ArrayList<Ban> arr = new ArrayList<>();
    // for (int i = 0; i < t; i++) {
    //   String ma = sc.next();
    //   String ban = sc.nextLine().trim();
    //   arr.add(new Ban(ma, ban));
    // }
    HashMap<String, String> map = new HashMap<>();
    for (int i = 0; i < t; i++) {
      map.put(sc.next(), sc.nextLine().trim());
    }

    int q = sc.nextInt();
    ArrayList<NV> nv = new ArrayList<>();
    for (int i = 0; i < q; i++) {
      String ma = sc.next();
      sc.nextLine();
      String ten = sc.nextLine();
      long base = sc.nextLong() * 1000L, day = sc.nextLong();
      nv.add(new NV(ma, ten, base, day));
    }

    // for (NV x : nv) {
    //   for (Ban y : arr) {
    //     if (x.ma.substring(3).equals(y.ma)) {
    //       System.out.printf("%s %s %s %d\n", x.ma, x.ten, y.ban, x.luong);
    //     }
    //   }
    // }

    String query = sc.next();
    System.out.println("Bang luong phong " + map.get(query) + ":");
    for (NV x : nv) {
      if (x.ma.substring(3).equals(query)) {
        System.out.printf("%s %s %d\n", x.ma, x.ten, x.luong);
      }
    }

    sc.close();
  }
}//