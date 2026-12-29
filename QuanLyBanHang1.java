import java.util.*;

public class QuanLyBanHang1 {
  public static class KH {
    static int i = 1;
    String ma, ten, gt, ns, dc;

    public KH(String ten, String gt, String ns, String dc) {
      this.ma = String.format("KH%03d", i++);
      this.ten = ten;
      this.gt = gt;
      this.ns = ns;
      this.dc = dc;
    }
  }

  public static class MH {
    static int i = 1;
    String ma, ten, dv;
    long mua, ban;

    public MH(String ten, String dv, long mua, long ban) {
      this.ma = String.format("MH%03d", i++);
      this.ten = ten;
      this.dv = dv;
      this.mua = mua;
      this.ban = ban;
    }
  }

  public static class HD {
    static int i = 1;
    String ma, mkh, mmh, tkh, dc, tmh, dv;
    long sl, mua, ban, tt;

    public HD(String mkh, String mmh, long sl) {
      this.ma = String.format("HD%03d", i++);
      this.mkh = mkh;
      this.mmh = mmh;
      this.sl = sl;
    }

    @Override
    public String toString() {
      return String.format(
        "%s %s %s %s %s %d %d %d %d",
        this.ma,
        this.tkh,
        this.dc,
        this.tmh,
        this.dv,
        this.mua,
        this.ban,
        this.sl,
        this.tt
      );
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();
    sc.nextLine();
    HashMap<String, KH> kh = new HashMap<>();
    for (int i = 0; i < n; i++) {
      String ten = sc.nextLine();
      String gt = sc.next();
      String ns = sc.next();
      sc.nextLine();
      String dc = sc.nextLine();
      KH y = new KH(ten, gt, ns, dc);
      kh.put(y.ma, y);
    }

    int m = sc.nextInt();
    HashMap<String, MH> mh = new HashMap<>();
    for (int i = 0; i < m; i++) {
      sc.nextLine();
      String ten = sc.nextLine();
      String dv = sc.next();
      long mua = sc.nextLong(), ban = sc.nextLong();
      MH z = new MH(ten, dv, mua, ban);
      mh.put(z.ma, z);
    }

    int p = sc.nextInt();
    ArrayList<HD> hd = new ArrayList<>();
    for (int i = 0; i < p; i++) {
      String mkh = sc.next(), mmh = sc.next();
      long sl = Integer.parseInt(sc.next());
      hd.add(new HD(mkh, mmh, sl));
    }

    for (HD x : hd) {
      KH y = kh.get(x.mkh);
      MH z = mh.get(x.mmh);

      x.tkh = y.ten;
      x.dc = y.dc;
      x.tmh = z.ten;
      x.dv = z.dv;
      x.mua = z.mua;
      x.ban = z.ban;
      x.tt = x.sl * x.ban;

      System.out.println(x);
    }

    sc.close();
  }
}