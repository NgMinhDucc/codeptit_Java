// import java.util.*;
// import java.io.*;

// public class ThongKeTuKhacNhauTrongFileVanBan {
//   public static void main(String[] args) throws IOException, FileNotFoundException {
//     File file = new File("VANBAN.in");
//     Scanner sc = new Scanner(file);
//     TreeMap<String, Integer> map = new TreeMap<>();

//     int n = Integer.parseInt(sc.nextLine().trim());
//     for (int i = 1; i <= n; i++) {
//       String line = sc.nextLine().toLowerCase().trim();
//       // String[] words = line.split("[\\s,.?!:;()/-]+");
//       String[] words = line.split("[^a-z0-9]");
//       for (String word : words) {
//         if (!word.isEmpty()) {
//           map.put(word, map.getOrDefault(word, 0) + 1);
//         }
//       }
//     }

//     ArrayList<String> arr = new ArrayList<>(map.keySet());
//     arr.sort((a, b) -> {
//         return map.get(b) - map.get(a);
//     });

//     for (String s : arr) {
//       System.out.println(s + " " + map.get(s));
//     }

//     sc.close();
//   }
// }

import java.util.*;
import java.io.*;

public class ThongKeTuKhacNhauTrongFileVanBan {
  public static class Words implements Comparable<Words> {
    String word;
    int freq;

    public Words(String word, int freq) {
      this.word = word;
      this.freq = freq;
    }

    @Override
    public int compareTo(Words other) {
      if (Integer.compare(this.freq, other.freq) == 0) return this.word.compareTo(other.word);
      return -Integer.compare(this.freq, other.freq);
    }

    @Override
    public String toString() {
      return String.format("%s %d", this.word, this.freq);
    }
  }
  public static void main(String[] args) throws IOException, FileNotFoundException {
    Scanner sc = new Scanner(new File("VANBAN.in"));
    HashMap<String, Integer> map = new HashMap<>();
    ArrayList<Words> arr = new ArrayList<>();
    
    int n = sc.nextInt();
    sc.nextLine();
    for (int i = 0; i < n; i++) {
      String[] w = sc.nextLine().trim().toLowerCase().split("[^a-z0-9]+");
      for (int j = 0; j < w.length; j++) {
        if (!w[j].isEmpty()) {
          if (map.get(w[j]) == null) {
            map.put(w[j], 1);
          } else {
            map.put(w[j], map.get(w[j]) + 1);
          }
        }
      }
    }

    for (String k : map.keySet()) {
      arr.add(new Words(k, map.get(k)));
    }
    Collections.sort(arr);
    for (Words w : arr) {
      System.out.println(w);
    }
    sc.close();
  }
}