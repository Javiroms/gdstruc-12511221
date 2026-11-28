public class PlayerQueue
{
    private PlayerNode head;
    private PlayerNode tail;
    private int count;

    public void enqueue(Player player)
    {
        PlayerNode playerNode = new PlayerNode(player);

        if (tail == null)
        {
            head = playerNode;
        }
        else
        {
            tail.setNextPlayer(playerNode);
        }

        tail = playerNode;
        count++;
    }

    public Player dequeue()
    {
        if (head == null)
        {
            return null;
        }

        Player player = head.getPlayer();
        head = head.getNextPlayer();

        if (head == null)
        {
            tail = null;
        }

        count--;
        return player;
    }

    public boolean isEmpty()
    {
        return head == null;
    }

    public int size()
    {
        return count;
    }

    public void printQueue()
    {
        PlayerNode current = head;
        System.out.print("Front -> ");
        while (current != null)
        {
            System.out.print(current.getPlayer());
            System.out.print(" -> ");
            current = current.getNextPlayer();
        }
        System.out.println("null");
    }
}