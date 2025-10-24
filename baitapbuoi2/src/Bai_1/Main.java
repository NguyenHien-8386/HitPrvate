package Bai_1;

import java.util.Collections;
import java.util.Scanner;

public class Main {
    int n;
    int[] a;

    public void TinhTong(Scanner sc) {
        System.out.println("Nhập sô lượng phần tử của mảng:");
        n = sc.nextInt();
        sc.nextLine();
        a = new int[n];
        int sum = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Nhập phần tử a[" + i + "] = ");
            a[i] = sc.nextInt();
            sc.nextLine();
        }
        for (int x : a) {
            sum += x;
        }
        System.out.println("mảng đã nhập là: ");
        for (int x : a) {
            System.out.print(x + " ");
        }
        System.out.println("\n tổng các phần tử trong mảng là: " + sum);
    }

    public void InPhanTu() {
        int Max = 0;
        for (int i = 0; i < n; i++) {
            if (Max < a[i]) {
                Max = a[i];
            }
        }
        int Min = a[0];
        for (int i = 0; i < n; i++) {
            if (Min > a[i]) {
                Min = a[i];
            }
        }
        System.out.println("phần tử lớn nhất trong mảng là: " + Max);
        System.out.println("Phần tử nhỏ nhất trong mảng là: " + Min);
    }

    public void SapXep() {
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
        }
        System.out.println("mảng đã sắp xếp tăng dần là: ");
        for (int x : a) {
            System.out.print(x + " ");
        }
        System.out.println("");
    }

    public void KiemTraSoNgt() {
        for (int i = 0; i < n; i++) {
            if (a[i] < 2) {
                System.out.println(a[i] + " không là số nguyên tố !");
                continue;
            }
            boolean soNgt = true;
            for (int j = 2; j <= Math.sqrt(a[i]); j++) {
                if (a[i] % j == 0) {
                    soNgt = false;
                    break;
                }
            }

            if (soNgt) {
                System.out.println(a[i] + " là số nguyên tố !");
            } else {
                System.out.println(a[i] + " không là số nguyên tố !");
            }
        }
    }


    public void KetThuc(Scanner sc) {
        System.out.print("bạn muốn kết thúc(Yes/No): ");
        String LuaChon = sc.nextLine();
        if (LuaChon.equalsIgnoreCase("yes")) {
            System.out.println("Dẫ kết thúc !");
            System.exit(0);
        } else {
            System.out.println("Tiếp túc !");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Main bai1 = new Main();
        while (true) {
            System.out.println("                 > MENU <");
            System.out.println("+---------------------------------------+");
            System.out.println("| 1. Tính tổng các phần tử trong mảng.  |");
            System.out.println("| 2. In ra phần tử lớn nhất và nhỏ nhất.|");
            System.out.println("| 3. Sắp xếp theo chiều tăng dần.       |");
            System.out.println("| 4. In ra số nguyên tố trong mảng.     |");
            System.out.println("| 5. Kết thúc.                          |");
            System.out.println("+---------------------------------------+");
            System.out.print("nhập lựa chọ của bạn: ");
            String Chon = sc.nextLine();
            switch (Chon) {
                case "1":
                    bai1.TinhTong(sc);
                    break;
                case "2":
                    bai1.InPhanTu();
                    break;
                case "3":
                    bai1.SapXep();
                    break;
                case "4":
                    bai1.KiemTraSoNgt();
                    break;
                case "5":
                    bai1.KetThuc(sc);
                    break;
                default:
                    System.out.println("không có lựa chọn này !");
            }
        }
    }
}
