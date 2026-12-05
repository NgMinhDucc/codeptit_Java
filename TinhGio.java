import java.util.*;

public class TinhGio {
  public static class TG implements Comparable<TG> {
    String id, ten, vao, ra;
    int gio, phut;

    public TG(String id, String ten, String vao, String ra) {
      this.id = id;
      this.ten = ten;
      this.vao = vao;
      this.ra = ra;

      int t1 = Integer.parseInt(vao.substring(0, 2)) * 60 + Integer.parseInt(vao.substring(3));
      int t2 = Integer.parseInt(ra.substring(0, 2)) * 60 + Integer.parseInt(ra.substring(3));
      int d = t2 - t1;
      this.gio = d / 60;
      this.phut = d % 60;
    }

    @Override 
    public int compareTo(TG other) {
      if (Integer.compare(this.gio, other.gio) == 0) return -Integer.compare(this.phut, other.phut);
      return -Integer.compare(this.gio, other.gio);
    }

    @Override 
    public String toString() {
      return String.format("%s %s %d gio %d phut", this.id, this.ten, this.gio, this.phut);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    ArrayList<TG> arr = new ArrayList<>();
    while (t-- > 0) {
      String id = sc.next();
      sc.nextLine();
      arr.add(new TG(id, sc.nextLine(), sc.next(), sc.next()));
    }
    Collections.sort(arr);
    for (TG x : arr) {
      System.out.println(x);
    }
    sc.close();
  }
}
