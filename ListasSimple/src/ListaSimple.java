public class ListaSimple {
    public Node head;

    public ListaSimple() {
        head = null;
    }

    public void insertAtStart(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        this.head = newNode;
    }

    public void showList() {
        Node aux = this.head;

        while (aux != null) {
            System.out.println(aux.data + " ");
            System.out.println("---------");
            aux = aux.next;
        }

    }
    public void insertAtLast(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
        } else {
            Node aux = head;

            while (aux.next != null) {
                aux = aux.next;
            }

            aux.next = newNode;
        }
    }

}