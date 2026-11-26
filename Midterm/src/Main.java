import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Random random = new Random();
        CardStack playerDeck = new CardStack();
        CardStack discardedPile = new CardStack();
        ArrayList<Card> hand = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        String[] cardNames = {"Fireball", "Healing Potion", "Iron Sword", "Shield Wall", "Lightning Bolt",
                "Goblin", "Dragon", "Ice Shard", "Mana Crystal", "Shadow Cloak"};


        for (int i = 0; i < 30; i++)
        {
            playerDeck.push(new Card(cardNames[random.nextInt(cardNames.length)]));
        }

        int round = 1;


        while (!playerDeck.isEmpty())
        {
            int command;
            int x = random.nextInt(5) + 1;


            do
            {
                command = random.nextInt(3);
            }
            while ((command == 1 && hand.isEmpty()) || (command == 2 && discardedPile.isEmpty()));

            System.out.println("=== Round " + round + " ===");

            if (command == 0)
            {
                x = Math.min(x, playerDeck.size()); //can't draw more than what's left
                System.out.println("Command: Draw " + x + " card(s)");

                for (int i = 0; i < x; i++)
                {
                    hand.add(playerDeck.pop());
                }
            }
            else if (command == 1)
            {
                x = Math.min(x, hand.size());
                System.out.println("Command: Discard " + x + " card(s)");

                for (int i = 0; i < x; i++)
                {
                    Card discarded = hand.remove(random.nextInt(hand.size()));
                    discardedPile.push(discarded);
                }
            }
            else
            {
                x = Math.min(x, discardedPile.size());
                System.out.println("Command: Get " + x + " card(s) from the discarded pile");

                for (int i = 0; i < x; i++)
                {
                    hand.add(discardedPile.pop());
                }
            }


            System.out.println("Cards in hand (" + hand.size() + "):");
            if (hand.isEmpty())
            {
                System.out.println("  (none)");
            }
            for (int i = 0; i < hand.size(); i++)
            {
                System.out.println("  " + (i + 1) + ". " + hand.get(i));
            }
            System.out.println("Remaining cards in player deck: " + playerDeck.size());
            System.out.println("Cards in discarded pile: " + discardedPile.size());
            System.out.println();

            round++;

           
            if (!playerDeck.isEmpty())
            {
                System.out.println("Press Enter to continue...");
                scanner.nextLine();
            }
        }

        System.out.println("The player deck is empty. Game over!");
    }
}
