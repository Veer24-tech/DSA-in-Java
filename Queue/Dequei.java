import java.util.*;
public class  Dequei{
    public  static class Qudeque{
         
        Deque<Integer>deque=new LinkedList<>();
        public void  add(int data){
            deque.addLast(data);
        }

        public int remove(){
          return   deque.removeFirst();
        }

        public int get(){
            return deque.getFirst();
        }
    }
    public static void main(String args[]){
        Qudeque  queue=new  Qudeque();
        queue.add(1);
        queue.add(2);
        queue.add(3);
        System.out.println(queue.deque);
        queue.remove();
        System.out.print(queue.deque);
    }

}