public class SimpleHashtable
{
    private Player[] hashtable;

    public SimpleHashtable()
    {
        hashtable = new Player[10];
    }

    private int hashKey(String key)
    {
        return key.length() % hashtable.length;
    }

    public void put(String key, Player player)
    {
        int hashedKey = hashKey(key);
        int i = hashedKey;

        do
        {
            if(hashtable[i] == null)
            {
                hashtable[i] = player;
                return;
            }
            i = (i + 1) % hashtable.length;
        }
        while (i != hashedKey);

        System.out.println("Sorry the element in this position is already occupied");

    }

    private int findKey(String key)
    {
        int hashedKey = hashKey(key);
        int i = hashedKey;

        do
        {
            if(hashtable[i] == null)
            {
                return -1;
            }
            if (hashtable[i].getName().equals(key))
            {
                return i;
            }
            i = (i + 1) % hashtable.length;
        }

        while (i != hashedKey);
        return -1;
    }

    public Player get(String key)
    {
        int index = findKey(key);
        return index == -1 ? null : hashtable[index];
    }

    public Player remove(String key)
    {
        int index = findKey(key);
        if (index == -1)
        {
            return null;
        }
        Player removed = hashtable[index];
        hashtable[index] = null;

        int i = (index + 1) % hashtable.length;
        while (hashtable[i] != null)
        {
            Player player = hashtable[i];
            hashtable[i] = null;
            put(player.getName(), player);
            i = (i + 1) % hashtable.length;
        }
        return removed;
    }

    public void printHashTable()
    {
        System.out.println("Hashtable:");
        for(int i = 0; i < hashtable.length; i++)
        {
            System.out.println("Element in : " + i + " : " + hashtable[i]);
        }
    }

}