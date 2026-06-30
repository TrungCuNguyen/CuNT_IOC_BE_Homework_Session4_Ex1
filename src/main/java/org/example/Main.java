package org.example;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập số lượng phần tử của mảng: ");
        int length = Integer.parseInt(sc.nextLine());
        int[] array = new int[length];

        System.out.println("Nhập các phần tử của mảng: ");
        for (int i = 0; i < length; i++) {
            System.out.printf("Phần tử thứ %d: ", i + 1);
            array[i] = Integer.parseInt(sc.nextLine());
        }

        boolean swapped;
        for (int i = 0; i < length - 1; i++) {
            swapped = false;
            for (int j = 0; j < length - 1 - i; j++) {
                if (array[j] < array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j+ 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }
            if(!swapped) break;
        }
        System.out.println("Mảng sau khi sắp xếp giảm dần: ");
        for (int i : array) {
            System.out.printf("%d ", i);
        }
        sc.close();
    }
}
//Viết chương trình Java để sắp xếp một mảng số nguyên theo thứ tự giảm dần bằng thuật toán sắp xếp nổi bọt.
//
//
//Yêu Cầu:
//Khởi Tạo Mảng:
//Người dùng nhập kích thước của mảng
//Người dùng nhập từng giá trị cho mảng số nguyên
//Sắp Xếp:
//Sử dụng thuật toán sắp xếp nổi bọt để sắp xếp mảng theo thứ tự giảm dần
//Đầu Ra:
//Hiển thị mảng đã sắp xếp