import java.util.*;
public class SOE 
{
 
    public static void main(String[] args)
    {
      //time: o(n log(log n)), space: o(n)
      int n = 13;

      //step 1: index = the number, true = still might be prime
      boolean[] arr = new boolean[n+1];
      Arrays.fill(arr,true);

      //step 2: only go till sqrt(n), every composite has a prime factor <= sqrt(n)
      for(int i=2;i*i<=n;i++)
      {
         //step 3: already crossed out by a smaller prime, so its multiples are done too
         if(arr[i] == false)
         {
            continue;
         }
         //step 4: cross out multiples of i, start at i*i because smaller multiples
         //like 2*i, 3*i were already crossed out by smaller primes
         for(int j=i*i;j<=n;j+=i)
         {
            arr[j] = false;
         }
      }

      //step 5: whatever is still true from 2 to n is prime
      for(int i=2;i<=n;i++)
      {
        if(arr[i] == true)
        {
            System.out.println(i+" ,");
        }
      }
    }
}
