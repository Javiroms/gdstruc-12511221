public class Main {
    public static void main(String[] args){
        Tree tree = new Tree();

        tree.insert(25);
        tree.insert(17);
        tree.insert(29);
        tree.insert(10);
        tree.insert(16);
        tree.insert(-5);
        tree.insert(68);
        tree.insert(55);

        tree.traverseInOrderDescending();
        System.out.println("\nMin Value: " + tree.getMin().getData());
        System.out.println("Max Value: " + tree.getMax().getData());
    }
}