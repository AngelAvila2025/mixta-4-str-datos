public class Main {
    public static void main(String[] args) {

        ListaSimple list = new ListaSimple();

        //list.insertAtStart(10);
        //list.insertAtStart(5);
        //list.insertAtStart(40);

        list.insertAtLast(10);
        list.insertAtLast(5);
        list.insertAtLast(40);
        list.showList();
    }
}