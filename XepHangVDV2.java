import java.util.*;
import java.time.*;
import java.time.format.*;

public class XepHangVDV2 {
  public static class VDV implements Comparable<VDV> {
    static int i = 1;
    String ma, ten, ns;
    LocalTime xp, vd, thuc, uutien, hang;
    int tuoi, xh;

    public VDV(String ten, String ns, LocalTime xp, LocalTime vd) {
      this.ma = String.format("VDV%02d", i++);
      this.ten = ten;
      this.xp = xp;
      this.vd = vd;
      this.tuoi = 2021 - Integer.parseInt(ns.substring(6));

      long sec = Math.abs(this.vd.toSecondOfDay() - this.xp.toSecondOfDay()); // doi thoi gian thanh giay
      this.thuc = LocalTime.ofSecondOfDay(sec); // doi lai ve localtime

      if (this.tuoi >= 32) this.uutien = LocalTime.of(0,0,3);
      else if (this.tuoi >= 25) this.uutien = LocalTime.of(0,0,2);
      else if (this.tuoi >= 18) this.uutien = LocalTime.of(0,0,1);
      else this.uutien = LocalTime.of(0,0,0);

      long secc = this.thuc.toSecondOfDay() - this.uutien.toSecondOfDay();
      this.hang = LocalTime.ofSecondOfDay(secc);
    }

    @Override
    public int compareTo(VDV other) {
      return this.hang.compareTo(other.hang);
    }

    @Override
    public String toString() {
      DateTimeFormatter fmt = DateTimeFormatter.ofPattern("HH:mm:ss");
      return String.format("%s %s %s %s %s %d", this.ma, this.ten, this.thuc.format(fmt), this.uutien.format(fmt), this.hang.format(fmt), this.xh);
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    ArrayList<VDV> arr = new ArrayList<>();
    ArrayList<LocalTime> time = new ArrayList<>();
    for (int i = 0; i < t; i++) {
      sc.nextLine();
      String ten = sc.nextLine();
      String ns = sc.next();
      String i1 = sc.next(), i2 = sc.next(); // input as strings then parse to localtime
      LocalTime xp = LocalTime.parse(i1), vd = LocalTime.parse(i2);
      VDV x = new VDV(ten, ns, xp, vd);
      arr.add(x);
      time.add(x.hang);
    }

    Collections.sort(time);
    HashMap<LocalTime, Integer> map = new HashMap<>();
    for (int i = 0; i < t; i++) {
      if (map.get(time.get(i)) == null) map.put(time.get(i), i + 1);
    }
    for (VDV x : arr) {
      x.xh = map.get(x.hang);
    }

    Collections.sort(arr);
    for (VDV x : arr) {
      System.out.println(x);
    }
    sc.close();
  }
}