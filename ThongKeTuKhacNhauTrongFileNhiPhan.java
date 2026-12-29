// import java.util.*;
// import java.io.*;

// @SuppressWarnings("unchecked")
// public class ThongKeTuKhacNhauTrongFileNhiPhan {
//   public static void main(String[] args) throws Exception{
//     ObjectInputStream object = new ObjectInputStream(new FileInputStream("DATA.in"));
//     ArrayList<String> arr = (ArrayList<String>) object.readObject();
//     TreeMap<String, Integer> map = new TreeMap<>();

//     for (String str : arr) {
//       String s = str.toLowerCase().trim();
//       String[] words = s.split("[^a-z0-9]+");
//       for (String word : words) {
//         if (!word.isEmpty()) {
//           map.put(word, map.getOrDefault(word, 0) + 1);
//         }
//       }
//     }

//     ArrayList<String> list = new ArrayList<>(map.keySet());
//     list.sort((a, b) -> {
//       return map.get(b) - map.get(a);
//     });

//     for (String s : list) {
//       System.out.println(s + " " + map.get(s));
//     }

//     object.close();
//   }
// }

import java.util.*;
import java.io.*;

@SuppressWarnings("unchecked")
public class ThongKeTuKhacNhauTrongFileNhiPhan {
  public static class Word implements Comparable<Word> {
    String word;
    int freq;

    public Word(String word, int freq) {
      this.word = word;
      this.freq = freq;
    }

    @Override
    public int compareTo(Word other) {
      if (Integer.compare(this.freq, other.freq) == 0) return this.word.compareTo(other.word);
      return -Integer.compare(this.freq, other.freq);
    }

    @Override
    public String toString() {
      return String.format("%s %d", this.word, this.freq);
    }
  }
  public static void main(String[] args) throws IOException, FileNotFoundException, ClassNotFoundException { // throws Exception
    ObjectInputStream oishi = new ObjectInputStream(new FileInputStream("DATA.in"));
    ArrayList<String> arr = (ArrayList<String>) oishi.readObject();
    HashMap<String, Integer> map = new HashMap<>();
    for (String s : arr) {
      String[] w = s.trim().toLowerCase().split("[^a-z0-9]+");
      for (int i = 0; i < w.length; i++) {
        if (!w[i].isEmpty()) {
          if (map.get(w[i]) == null) {
            map.put(w[i], 1);
          } else {
            map.put(w[i], map.get(w[i]) + 1);
          }
        }
      }
    }

    ArrayList<Word> res = new ArrayList<>();
    for (String k : map.keySet()) {
      res.add(new Word(k, map.get(k)));
    }
    Collections.sort(res);
    for (Word x : res) {
      System.out.println(x);
    }

    oishi.close();
  }
}