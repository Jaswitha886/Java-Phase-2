//Single Linked List

import java.util.*;
class Demo{
    static class Node{
        int data;
        Node next;
        Node (int data){
            this.data=data;
            this.next=null;
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the node: ");
        int n=sc.nextInt();
        Node head=null;
        Node tail=null;
        for(int i=0;i<n;i++){
            int value=sc.nextInt();
            Node nn=new Node(value);
            if(head==null){
                head=nn;
                tail=nn;
            }else{
                tail.next=nn;
                tail=nn;
            }
        }
        System.out.println("Linked list: ");
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
}



// Double Linked List


import java.util.*;
class Demo{
    static class Node{
        int data;
        Node next;
        Node prev;
        Node (int data){
            this.data=data;
            this.next=null;
            this.prev=null;
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the node: ");
        int n=sc.nextInt();
        Node head=null;
        Node tail=null;
        for(int i=0;i<n;i++){
            int value=sc.nextInt();
            Node nn=new Node(value);
            if(head==null){
                head=nn;
                tail=nn;
            }else{
                tail.next=nn;
                nn.prev=tail;
                tail=nn;
            }
        }
        System.out.println("Linked list: ");
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
}
