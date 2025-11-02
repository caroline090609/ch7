public class Chapter7{
    public static void main (String [] args) {
        boolean [] prime = sieve(100);
        for(int i = 0; i < prime.length; i++) {
            System.out.println(i + ": " + prime[i]);
        }
        
        int [] arr = {2, 4, 6};
        System.out.println(areFactors(24, arr));
        
        int [] numOfTime = letterHist("pineapple");
        for (int i = 0; i < numOfTime.length; i++) {
            System.out.print(numOfTime[i] + " ");
        }
        System.out.println(" ");
        
        System.out.println(anagram("pots", "stop"));
        System.out.println(anagram("allen downey", "well annoyed"));
    }
    
    public static boolean[] sieve (int n) {
        boolean[] sieve = new boolean[n];
        for(int i = 0; i < n; i++) {
            sieve[i] = true;
        }
        sieve[0] = false;
        sieve[1] = false;
        int i = 2; 
        while (i < n){
            while (i < n && sieve[i] == false) {
                i++;
            }
            int currentPrime = i;
            while (i < n){
                i += currentPrime;
                if(i < n) {
                    sieve[i] = false;
                }
            }
            i = currentPrime + 1;
        }
        return sieve;
    }
    
        
    public static boolean areFactors(int n, int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (n % arr[i] != 0) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean arePrimeFactors(int n, int[] maybePrime) {
          boolean[] prime = sieve(n);
          int product = 1;
          for (int i = 0; i < maybePrime.length; i++) {
             int valid = maybePrime[i];
             if(valid < 2 || valid >= prime.length || !prime[valid]) {
                 return false;
             }
             product *= valid;
          }
          if (product != n) {
              return false; 
          }
          return true;
    }
    
    public static int[] letterHist(String str) {
        int [] numOfTime = new int[26];
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != ' ') {
                int index = str.charAt(i) - 'a';
                numOfTime[index] ++;
            }
        }
        return numOfTime;
    }
    
     public static boolean anagram(String str1, String str2) {
        int [] str1Arr = letterHist(str1);
        int [] str2Arr = letterHist(str2);
        for (int i = 0; i < str1Arr.length; i++) {
            if (str1Arr[i] != str2Arr[i]) {
                return false;
            }
        }
        return true;
    }
    }