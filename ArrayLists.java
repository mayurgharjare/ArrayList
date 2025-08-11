package Arraylist;
import java.util.ArrayList;
import java.util.Collections;

public class ArrayLists {
    public static void main(String args[]){
        ArrayList<Integer> List = new ArrayList<>();
        //add elements
        List.add(1);
        List.add(2);
        List.add(3);
        List.add(4);
        System.out.println(List);
        //get elements
        int element = List.get(2);
        System.out.println(element);

        //add el in between
        List.add(1,5);
        System.out.println(List);

        //set element
        List.set(0,5);
        System.out.println(List);

        //remove elements
        List.remove(3);
        System.out.println(List);

        //size
        int size = List.size();
        System.out.println(size);

        //loop
        for(int i =0;i<List.size();i++){
            System.out.print(List.get(i));

        }
        System.out.println( );

        //sorting
        Collections.sort(List);
        System.out.println(List);





    }
    
}
