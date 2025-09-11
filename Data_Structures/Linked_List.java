public class Linked_List {
    static node head;
    static class node{
        int data;
        node next;
        node (int value){
            data = value;
            next = null;
        }
    }
     static void printList(){
        node p = head;
        System.out.println("\n");

        while(p != null){
            System.out.println(" " + p.data + " ");
            p = p.next;
        }
        System.out.println("]");

     }
     static void insertatbegin(int data){
        node lk = new node(data);

        lk.next = head;

        head = lk;
     }
public static void main(String args[]){
    insertatbegin(12);
    insertatbegin(22);

    printList();

    k = searchlist(16);
    if ( k == 1)
    System.out.println("\n Element is found");
    else{
        System.out.println()
}

}
