//Ayush narayan ojha

import java.util.*;
public class Klass {
    static class Kueue{
        static int max=10;
        static int front=-1;
        static int rear=-1;
        static int queue[]=new int[max];

        public static boolean isEmpty() {
            return front == -1 || front > rear;

            
        }
        public static int peek() {
            if(isEmpty()) {
                System.out.println("the queue is empty");
                return -1;
            } else {
                return queue[front];
            }
        }

        public static void delete() {
            if(front==-1 || front>rear) {
                System.out.println("the queue is the under flow condition");

            } else {
                System.out.println("your element deleted, the element was:- "+ queue[front]);
                front++;
                if(front>rear) {
                    front=rear=-1; 
                }
            }
        }

        public static void insert(int n) {
            if(rear==max-1) {
                System.out.println("the queue is in the overflow condition and number cannot be taken as input");
                return;
            }
            else if(front==-1 && rear==-1) {
                front++;
                rear++;
                queue[rear]=n;

            } else {
                rear++;
                queue[rear]=n;
            }
        }
        public static void traverse(int arr[]){
            if(front==-1||front> rear) {
                System.out.println("the queue is empty");
                return;
            }
            for(int i=front; i<=rear; i++) {
                System.out.print(arr[i]+" ");
            }
        }


    }
    public static void main(String args[]) {
        Kueue k = new Kueue();
        k.insert(10);
        k.insert(12);
       // k.delete();
        k.insert(30);

        k.traverse(Kueue.queue);

    }
    
}
