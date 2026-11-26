public class PlayerLinkedList
{
    private PlayerNode head;
    private int count;

    public void addToFront(Player player)
    {
        PlayerNode playerNode = new PlayerNode(player);
        playerNode.setNextPlayer(head);
        head = playerNode;
        count++;
    }

    // 1. Using the Linked List class, create a function that removes the first element.
    public void deletedElement()
    {
        if (head != null)
        {
            head = head.getNextPlayer();
            count--; //if an element is deleted
        }

    }

    //2.Using the Linked List class, create a size() function that determines how many elements are present in your Linked List.
    //Bonus if it's an in-place counter, meaning it automatically updates the count whenever you remove or add an element.
    public int size ()
    {
        return count;
    }

    //3.Using the LinkedList class, create a contains() and indexOf() function similar to our ArrayList.
    public boolean contains(Player player)
    {
        return indexOf(player) != -1;
    }

    public int indexOf(Player player)
    {
        PlayerNode current = head;
        int index = 0;
        while (current != null)
        {
            if (current.getPlayer().equals(player))
            {
                return index;
            }
            index++;
            current = current.getNextPlayer();
        }
        return -1;
    }

    public void printLinkedList()
    {
        PlayerNode current = head;
        System.out.print("Head -> ");
        while (current != null)
        {
            System.out.print(current.getPlayer());
            System.out.print(" -> ");
            current = current.getNextPlayer();
        }
        System.out.print(" null ");
    }
}
