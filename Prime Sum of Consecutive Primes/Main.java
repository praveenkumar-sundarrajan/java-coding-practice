import java.util.*;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // Step 1: Sieve to find primes
        boolean[] prime = new boolean[n+1];
        Arrays.fill(prime, true);

        if(n >= 0) prime[0] = false;
        if(n >= 1) prime[1] = false;

        for(int i = 2; i * i <= n; i++)
        {
            if(prime[i])
            {
                for(int j = i * i; j <= n; j += i)
                {
                    prime[j] = false;
                }
            }
        }

        // Step 2: Store primes in list
        List<Integer> primes = new ArrayList<>();
        for(int i = 2; i <= n; i++)
        {
            if(prime[i])
                primes.add(i);
        }

        // Step 3: Sum consecutive primes starting from 2
        int sum = 0;
        int count = 0;

        for(int i = 0; i < primes.size(); i++)
        {
            sum += primes.get(i);

            if(sum > n)
                break;

            if(sum <= n && prime[sum] && i > 0) // at least 2 primes used
            {
                count++;
            }
        }

        System.out.println(count);
    }
}
Example: N = 20

Prime numbers:

2, 3, 5, 7, 11, 13, 17, 19

Now cumulative sum starting from 2:

2 → not count (must be sum of at least 2 primes)
2 + 3 = 5 ✅ (prime ≤ 20)
2 + 3 + 5 = 10 ❌
2 + 3 + 5 + 7 = 17 ✅
2 + 3 + 5 + 7 + 11 = 28 ❌ (greater than 20)

So valid primes:
5, 17

Answer = 2