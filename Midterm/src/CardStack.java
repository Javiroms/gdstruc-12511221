public class CardStack
{
    private CardNode top;
    private int count;


    public void push(Card card)
    {
        CardNode cardNode = new CardNode(card);
        cardNode.setNextCard(top);
        top = cardNode;
        count++;
    }


    public Card pop()
    {
        if (top == null)
        {
            return null;
        }

        Card card = top.getCard();
        top = top.getNextCard();
        count--;
        return card;
    }


    public Card peek()
    {
        if (top == null)
        {
            return null;
        }

        return top.getCard();
    }

    public boolean isEmpty()
    {
        return top == null;
    }

    public int size()
    {
        return count;
    }
}