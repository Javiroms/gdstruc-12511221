class Main2
{
    //int main()
    public static void main(String[] args)
    {
        //c++ int numbers[5]
        int[] numbers = new int[10];

        numbers[0] = 400;
        numbers[1] = 90;
        numbers[2] = 67;
        numbers[3] = 70;
        numbers[4] = 50;
        numbers[5] = 9;
        numbers[6] = 80;
        numbers[7] = 45;
        numbers[8] = 55;
        numbers[9] = -73;

        System.out.println("Before Selection Sort");
        for(int i = 0; i < numbers.length; i++)
        {
            System.out.print(numbers[i]+ " ");
        }

        //look for the smallest value first and put it at the end
        int smallestValue = 0;
        for(int searchIdx = 1; searchIdx < numbers.length; searchIdx++)
        {
            if(numbers[searchIdx] < numbers[smallestValue])
            {
                smallestValue = searchIdx;
            }
        }
        int value = numbers[numbers.length - 1];
        numbers[numbers.length - 1] = numbers[smallestValue];
        numbers[smallestValue] = value;

        //SelectionSort O(n^2)
        for(int curIdx = numbers.length -1; curIdx >= 1; curIdx--) //descending order
        {
            int largestIndex = curIdx;

            //search per index
            for (int searchIdx = 0; //
                 searchIdx<curIdx;
                 searchIdx++)
            {
                //replacing the value in the largest index
                if(numbers[searchIdx] < numbers[largestIndex])
                {
                    largestIndex = searchIdx;
                }
            }

            //swapping
            int largestNumber = numbers[largestIndex];
            numbers[largestIndex] = numbers[curIdx];
            numbers[curIdx] = largestNumber;
        }


        System.out.println("\nAfter Selection Sort (In descending order)");
        for(int i = 0; i < numbers.length; i++)
        {
            System.out.print(numbers[i]+ " ");
        }


    }


}