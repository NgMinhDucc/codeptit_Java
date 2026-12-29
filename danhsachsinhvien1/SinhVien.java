package danhsachsinhvien1;

import java.util.*;
import java.io.*;
import java.text.*;

public class SinhVien implements Serializable {
  static SimpleDateFormat fmt = new SimpleDateFormat("dd/MM/yyyy");

  String ma, ten, lop;
  Date ngaysinh;
  float gpa;

  public SinhVien(int ma, String ten, String lop, String ngaysinh, float gpa) throws Exception {
    this.ma = String.format("B20DCCN%03d", ma);
    this.ten = ten;
    this.lop = lop;
    this.ngaysinh = fmt.parse(ngaysinh);
    this.gpa = gpa;
  }

  @Override
  public String toString() {
    return String.format("%s %s %s %s %.2f", this.ma, this.ten, this.lop, fmt.format(this.ngaysinh), this.gpa);
  }
}