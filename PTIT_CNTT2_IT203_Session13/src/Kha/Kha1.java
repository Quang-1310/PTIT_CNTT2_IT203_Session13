package Kha;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class Kha1 {
    public static void main(String[] args) {
        ArrayList<Double> arrayList = new ArrayList<>(Arrays.asList(36.5, 40.2, 37.0, 12.5, 39.8, 99.9, 36.8));
        Iterator<Double> iterator = arrayList.iterator();
        double sum = 0;
        System.out.print("Danh sach ban dau: ");
        for(Double element : arrayList){
            System.out.printf("%.1f ", element);
        }
        while(iterator.hasNext()){
            Double element = iterator.next();

            if(element < 34.0 || element > 42.0){
                iterator.remove();
            }
            else {
                sum+= element;
            }
        }
        System.out.print("\nDanh sach sau khi loc: ");
        for(Double element : arrayList){
            System.out.printf("%.1f ", element);
        }
        System.out.printf("\nNhiet do trung binh: %.2f", sum/arrayList.size());
    }
}
