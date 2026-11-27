package OOPS;
class ArrayList{     // user defined data structure
    int[] arr;
    int idx =0;
    int capacity;
    int size = 0;
    ArrayList(int capacity){
        arr = new int[capacity];
    }
    void add(int ele){
        if(idx == arr.length){
            int[] arr2 = new int[arr.length*2];
            for(int i =0; i<arr.length; i++){
                arr2[i] = arr[i];
            }
            arr = arr2;
        }
       arr[idx++] = ele;
       size++;
    }
    void removeFromEnd(){
        idx--;
        size--;
    }
    void remove(int index){

    }
    void add(int index, int val){
        
    }

    void capacityIncrease(){
        int[] arr2 = new int[arr.length*2];
            for(int i =0; i<arr.length; i++){
                arr2[i] = arr[i];
            }
            arr = arr2;
    }
    int capacity(){
        return arr.length;
    }
    int get(int index){
        return arr[index];
    }
    void set(int index, int val){
        arr[index] = val;
    }
    void display(){
        for(int i =0; i<size; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}
public class OwnArrayList{
    public static void main(String[] args){
        ArrayList arr = new ArrayList(8);
        System.out.println(arr.size);
        arr.add(10);
        arr.add(20);
        arr.add(30);
        System.out.println(arr.size);
        arr.display();
        System.out.println(arr.get(1));
        arr.add(40);
        arr.display();
}
}