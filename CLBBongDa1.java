import java.util.*;

public class CLBBongDa1 {
  public static class Club {
    String id, ten;
    long gia;

    public Club(String id, String ten, long gia) {
      this.id = id;
      this.ten = ten;
      this.gia = gia;
    }
  }

  public static class Match implements Comparable<Match> {
    String id, tenCLB;
    long cdv, dt;

    public Match(String id, long cdv) {
      this.id = id;
      this.cdv = cdv;
    }

    public void setTen(String ten) {
      this.tenCLB = ten;
    }

    public void setDT(long gia) {
      this.dt = gia * this.cdv;
    }

    @Override
    public int compareTo(Match other) {
      if (Long.compare(this.dt, other.dt) == 0) {
        return this.tenCLB.compareTo(other.tenCLB);
      }
      return -Long.compare(this.dt, other.dt);
    }

    @Override
    public String toString() {
      return String.format("%s %s %d", this.id, this.tenCLB, this.dt);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    ArrayList<Club> clubs = new ArrayList<>();
    while (t-- > 0) {
      String id = sc.next();
      sc.nextLine();
      String ten = sc.nextLine();
      long gia = sc.nextLong();
      clubs.add(new Club(id, ten, gia));
    }

    int n = sc.nextInt();
    sc.nextLine();
    ArrayList<Match> matches = new ArrayList<>();
    for (int i = 0; i < n; i++) {
      String ip = sc.nextLine();
      String id = ip.substring(0, 4);
      long cdv = Long.parseLong(ip.substring(5));
      matches.add(new Match(id, cdv));
    }

    for (int i = 0; i < n; i++) {
      for (Club x : clubs) {
        if (x.id.equals(matches.get(i).id.substring(1, 3))) {
          matches.get(i).setTen(x.ten);
          matches.get(i).setDT(x.gia);
        }
      }
    }
    Collections.sort(matches);

    for (Match x : matches) {
      System.out.println(x);
    }
    sc.close();
  }
}
