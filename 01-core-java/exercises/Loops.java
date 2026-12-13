public class Loops {
    public static void main(String[] args) 
{
  for(int i = 1; i <= 10; i++)
  {   
    if (i == 4)
    {
        System.out.println("Skipping invalid transaction number: " + i);
        continue;
    }
    if (i ==8)
    {
        System.out.println("Critical failure at transaction #8");
        System.out.println("Batch processing terminated.");
        break;
    }
    System.out.println("Processing Transaction #: " + i);
  }
}
}
    
    /* Implementation for a For Loop:
    
    for(int i = 1; i <=10; i++)
    {   
        System.out.println("Transaction Number: " + i);
     }
    System.out.println("All transactions processed successfully.");
 
    */

     /* Implementation for a While Loop:
    int pendingTransactions = 5;
    while(pendingTransactions > 0)
    {
        System.out.println("Processing transaction. Remaining: " + pendingTransactions);
        pendingTransactions--;
    }
    System.out.println("All transactions processed successfully.");*/

    /* Implementation for a Do-While Loop:
    int connectionAttempt = 1;
    do
    {
        System.out.println("Attempting to connect to the server. Attempt number: " +  connectionAttempt);
         connectionAttempt++;
    } while (connectionAttempt <= 3);
    System.out.println("Maximum connection attempts reached. Please check your network settings.");
}*/