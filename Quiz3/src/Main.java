import java.util.Random;
import java.util.Scanner;

void main()
{
    PlayerQueue queue = new PlayerQueue();
    Random random = new Random();
    Scanner scanner = new Scanner(System.in);

    int nextId = 1;
    int gamesMade = 0;
    int turn = 1;

    while (gamesMade < 10)
    {
        System.out.println("Turn " + turn);

        int x = random.nextInt(7) + 1;
        System.out.println(x + " player/s queued:");

        for (int i = 0; i < x; i++)
        {
            Player player = new Player(nextId, "Player " + nextId);
            queue.enqueue(player);
            System.out.println("  " + player);
            nextId++;
        }

        while (queue.size() >= 5 && gamesMade < 10)
        {
            gamesMade++;
            System.out.println("Game " + gamesMade + " started with:");

            for (int i = 0; i < 5; i++)
            {
                System.out.println("  " + queue.dequeue());
            }
        }

        System.out.println("Players in queue: " + queue.size());
        queue.printQueue();
        System.out.println("Games made: " + gamesMade);

        turn++;

        if (gamesMade < 10)
        {
            System.out.println("Press Enter to continue...");
            scanner.nextLine();
        }
    }

    System.out.println("10 games have been made. Program terminated.");
}
