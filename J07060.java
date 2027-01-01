import java.util.*;
import java.io.*;
import java.time.*;
import java.time.format.*;

public class J07060 {
	public static class MT {
		String ma, ten, ht;

		public MT(String ma, String ten, String ht) {
			this.ma = ma;
			this.ten = ten;
			this.ht = ht;
		}

		public String getTen() {
			return this.ten;
		}
	}

	public static class CT {
		static int i = 1;
		static DateTimeFormatter date = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		static DateTimeFormatter time = DateTimeFormatter.ofPattern("HH:mm");

		String ma, phong;
		LocalDate ngay;
		LocalTime gio;

		public CT(String ngay, String gio, String phong) {
			this.ma = String.format("C%03d", i++);
			this.ngay = LocalDate.parse(ngay, date);
			this.gio = LocalTime.parse(gio, time);
			this.phong = phong;
		}

		public String getNgay() {
			return this.ngay.format(date);
		}

		public String getGio() {
			return this.gio.format(time);
		}

		public String getPhong() {
			return this.phong;
		}
	}

	public static class LT implements Comparable<LT> {
		String nt, gt, mc, mm, mn, mp, tm;
		long sv;

		public LT(String mc, String mm, String mn, long sv) {
			this.mc = mc;
			this.mm = mm;
			this.mn = mn;
			this.sv = sv;
		}

		@Override
		public int compareTo(LT other) {
			if (this.nt.compareTo(other.nt) == 0) {
				if (this.gt.compareTo(other.gt) == 0) 
					return this.mc.compareTo(other.mc);
				return this.gt.compareTo(other.gt);
			}
			return this.nt.compareTo(other.nt);
		}

		@Override
		public String toString() {
			return String.format("%s %s %s %s %s %d", this.nt, this.gt, this.mp, this.tm, this.mn, this.sv);
		}
	}
	public static void main(String[] args) throws Exception {
		Scanner sc1 = new Scanner(new File("MONTHI.in"));
		Scanner sc2 = new Scanner(new File("CATHI.in"));
		Scanner sc3 = new Scanner(new File("LICHTHI.in"));

		int n = sc1.nextInt();
		LinkedHashMap<String, MT> mt = new LinkedHashMap<>();
		for (int i = 0; i < n; i++) {
			String ma = sc1.next();
			sc1.nextLine();
			String ten = sc1.nextLine(), ht = sc1.nextLine();
			mt.put(ma, new MT(ma, ten, ht));
		}

		int m = sc2.nextInt();
		LinkedHashMap<String, CT> ct = new LinkedHashMap<>();
		for (int i = 0; i < m; i++) {
			String ngay = sc2.next(), gio = sc2.next(), phong = sc2.next();
			CT c = new CT(ngay, gio, phong);
			ct.put(c.ma, c);
		}

		int p = sc3.nextInt();
		ArrayList<LT> lt = new ArrayList<>();
		for (int i = 0; i < p; i++) {
			String mc = sc3.next(), mm = sc3.next(), mn = sc3.next();
			long sv = sc3.nextLong();

			LT l = new LT(mc, mm, mn, sv);
			l.nt = ct.get(l.mc).getNgay();
			l.gt = ct.get(l.mc).getGio();
			l.mp = ct.get(l.mc).getPhong();
			l.tm = mt.get(l.mm).getTen();
			lt.add(l);
		}
		Collections.sort(lt);

		for (LT x : lt) {
			System.out.println(x);
		}

		sc1.close();
		sc2.close();
		sc3.close();
	}
}