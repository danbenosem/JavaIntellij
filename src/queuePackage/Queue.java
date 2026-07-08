package queuePackage;

public class Queue {


    private int [] array;
    private int size;
    private int topPointer;

    public Queue (int size){
        this.size=size;
        array=new int[size];
    }

    public boolean isEmpty(){
        return topPointer==0;
    }

    public boolean isFull(){
        return topPointer==size;
    }

    public void push(int element){
        array[topPointer]=element;
        topPointer++;


    }

    public void remove(){

        int removed_element= array[0];

        for(int index=0; index<topPointer-1; index++){
            array[index]=array[index+1];
        }

        topPointer--;


    }


    public int getCurrentPointer(){
        return topPointer;
    }




}
