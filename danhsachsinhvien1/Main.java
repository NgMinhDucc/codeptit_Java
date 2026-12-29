package danhsachsinhvien1;

import java.util.*;
import java.io.*;

public class Main {
  public static void main(String[] args) throws Exception {
    ObjectInputStream oishi = new ObjectInputStream(new FileInputStream("SV.in"));
    ArrayList<SinhVien> arr = (ArrayList<SinhVien>) oishi.readObject();

    for (SinhVien x : arr) {
      System.out.println(x);
    }

    oishi.close();
  }
}