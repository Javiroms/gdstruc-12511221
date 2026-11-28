public class Main
{
    public static void main(String[] args)
    {
        Player ploo = new Player(  134,  "Plooful",  135);
        Player wardell = new Player(  536,  "TSM WardelL",  640);
        Player deadlyJimmy = new Player(  32,  "DeadlyJimmy",  34);
        Player subroza = new Player(  4931,  "Subroza",  604);
        Player annieDro = new Player(  6919,  "C9 Annie",  593);

        SimpleHashtable hashtable = new SimpleHashtable();
        hashtable.put(ploo.getName(), ploo);
        hashtable.put(wardell.getName(), wardell);
        hashtable.put(deadlyJimmy.getName(), deadlyJimmy);
        hashtable.put(subroza.getName(), subroza);
        hashtable.put(annieDro.getName(), annieDro);

        System.out.println("Original: ");
        hashtable.printHashTable();

        System.out.println("\nRemoved: " + hashtable.remove("Plooful"));
        System.out.println("Removed: " + hashtable.remove("Nobody"));

        System.out.println("\nAfter remove: ");
        hashtable.printHashTable();

        System.out.println("\n" + hashtable.get("TSM WardelL"));
        System.out.println(hashtable.get("DeadlyJimmy"));
        System.out.println(hashtable.get("Subroza"));
        System.out.println(hashtable.get("C9 Annie"));
        System.out.println(hashtable.get("Plooful"));
    }
}