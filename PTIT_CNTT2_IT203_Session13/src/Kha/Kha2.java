package Kha;

import java.util.*;

public class Kha2 {
    public static void main(String[] args) {
        ArrayList<String> arrayList = new ArrayList<>(Arrays.asList("Paracetamol", "Ibuprofen", "Panadol", "Paracetamol", "Aspirin", "Ibuprofen"));
        ArrayList<String> newArray = new ArrayList<>();
        Iterator<String> iterator = arrayList.iterator();
        for(String element : arrayList){
            if(!newArray.contains(element)){
                newArray.add(element);
            }
        }
        Collections.sort(newArray);
        System.out.println("Output: " + newArray);
    }
}
