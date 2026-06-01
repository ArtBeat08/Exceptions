public class Main {

    public static void main(String[] args) {

        try {

            MyLinkedList list = new MyLinkedList(3);

            list.addLast(10);
            list.addLast(20);
            list.addLast(30);

            list.addLast(40);

        } catch (ListOverflowException e) {

            System.out.println(
                    "Помилка переповнення: "
                            + e.getMessage());
        }

        try {

            MyLinkedList list = new MyLinkedList(5);

            list.addLast(10);

            System.out.println(list.get(5));

        } catch (InvalidIndexException e) {

            System.out.println(
                    "Помилка індексу: "
                            + e.getMessage());

        } catch (EmptyListException e) {

            System.out.println(
                    "Список порожній: "
                            + e.getMessage());
        }

        try {

            MyLinkedList list = new MyLinkedList(5);

            list.addLast(-10);

        } catch (NegativeValueException e) {

            System.out.println(
                    "Помилка значення: "
                            + e.getMessage());
        }

        try {

            MyLinkedList list = new MyLinkedList(0);

        } catch (InvalidCapacityException e) {

            System.out.println(
                    "Помилка місткості: "
                            + e.getMessage());
        }

        try {

            MyLinkedList list = new MyLinkedList(10);

            list.addLast(10);
            list.addLast(20);
            list.addLast(30);

            list.addFirst(5);

            list.add(2, 15);

            list.printList();

            System.out.println(
                    "Елемент з індексом 2: "
                            + list.get(2));

            list.remove(1);

            list.printList();

            System.out.println(
                    "Size = "
                            + list.size());

            System.out.println(
                    "Capacity = "
                            + list.capacity());

        } catch (Exception e) {

            System.out.println(
                    "Помилка: "
                            + e.getMessage());
        }
    }
}