public class Main
{
    public static void main(String[] args)
    {
        PlayerLinkedList playerLinkedList = new PlayerLinkedList();

        //making the names into a variable for indexOf and contains
        Player mario = new Player(1, "Mario", 100);
        Player link = new Player(2, "Link", 150);
        Player samus = new Player(3, "Samus", 120);

        playerLinkedList.addToFront(mario);
        playerLinkedList.addToFront(link);
        playerLinkedList.addToFront(samus);


        System.out.println("Original list: ");
        playerLinkedList.printLinkedList();


        System.out.println("\nSize: " + playerLinkedList.size());


        System.out.println("\nSamus Index: " + playerLinkedList.indexOf(samus));
        System.out.println("Link Index: " + playerLinkedList.indexOf(link));
        System.out.println("Mario Index: " + playerLinkedList.indexOf(mario));

        //contains (original)
        System.out.println("\nContains Samus? " + playerLinkedList.contains(samus));
        System.out.println("Contains Link? " + playerLinkedList.contains(link));
        System.out.println("Contains Mario? " + playerLinkedList.contains(mario));



        playerLinkedList.deletedElement();
        System.out.println("\nList with the 1st element removed: ");
        playerLinkedList.printLinkedList();


        System.out.println("\nUpdated Size: " + playerLinkedList.size());


        System.out.println("\nSamus Index: " + playerLinkedList.indexOf(samus));
        System.out.println("Link Index: " + playerLinkedList.indexOf(link));
        System.out.println("Mario Index: " + playerLinkedList.indexOf(mario));

        //contains (without the first element)
        System.out.println("\nContains Samus? " + playerLinkedList.contains(samus));
        System.out.println("Contains Link? " + playerLinkedList.contains(link));
        System.out.println("Contains Mario? " + playerLinkedList.contains(mario));
    }
}