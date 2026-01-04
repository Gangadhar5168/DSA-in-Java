package com.vgp.dsa.singlyLinkedList;

public class SLLMain {
     public static void main(String args[]){
         System.out.println("hello from SLL");

         MySLL sll1 = new MySLL(1);
         sll1.append(2);
         sll1.prepend(32);
         sll1.printList();
//         System.out.println("removed node is "+sll1.removeLast().value);
         System.out.println("removed node is "+sll1.removeFirst().value);
      }
}
