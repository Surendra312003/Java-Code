import java.util.*;

//    Simple Program

/*public class Functions {
    public static void HelloWorld() {
        System.out.println("surivenom");
        
    }

    public static void main(String[] args) {
        System.out.println("suri");
        HelloWorld();

        
    }
}*/

//   Sum Function

/*public class Functions {
    public static int sum(int a, int b) { //  a,b are parameters or Formal parameters
        int sum = a + b;
        return sum;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int result = sum(a, b); // a,b are arguments or actual parameters
        System.err.println("sum:" + result);

    }
}*/

// Factorial of a number

/*public class Functions {
    public static int Factorial(int n) {
        int fact = 1;
        for (int i = n; i >= 1; i--) {
            fact = fact * i;
        }
        return fact;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int result = Factorial(n);
        System.err.println(result);

    }
}*/

//   Bionomial Coefficient (Factorial)

/*public class Functions {
    public static int Factorial(int n) {
        int fact = 1;
        for (int i = n; i >= 1; i--) {
            fact = fact * i;
        }
        return fact;
    }

    public static int binCoefficient(int n,int r) {
        int n_fact = Factorial(n);
        int r_fact = Factorial(r);
        int nmr_fact = Factorial(n - r);
        int bin = n_fact/ (r_fact * nmr_fact);
        return bin;
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();
        System.out.println(binCoefficient(n, r));
        
        
    }
}*/

// Function overloading

/*public class Functions {
    public static int sum(int a, int b) {
        return a + b;
    }

    public static int sum(int a, int b, int c) {
        return a + b + c;
    }

    public static float sum(float a, float b) {
        return a + b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int s = sum(a, b);
        int s_1 = sum(a, b, c);
        System.out.println("s=" + s + " && s_1=" + s_1);

    }
}*/

// printing prime numbers up to n

/*public class Functions {
    public static int Prime (int n) {
        int count=0;
        for (int i = 2; i <= n; i++) {
            count = 0;
            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    count++;
                }
            }
            if (count == 2) {
                System.out.print(i+" ");
            }
        }
       
        return 0;
        
     }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println(Prime(a));


    }
}*/

//   Binary to Decimal
// public class Functions {
//     public static void BinToDecimal(int n) {
//         int pow = 0;
//         int dec = 0;
//         while (n > 0) {
//             int ld = n % 10;
//             dec = dec + (ld * (int) Math.pow(2, pow));
//             pow++;
//             n = n / 10;
//         }
//         System.out.println("decm=" + dec);

//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         //int n = sc.nextInt();
//         BinToDecimal(101);

//     }
// }




// Reversing array


public class Functions {

    public static void arr(int ar[]/* , int n*/) {
        int first = 0;
        int last = ar.length-1;
        while (first < last) {
            int temp = ar[last];
            ar[last] = ar[first];
            ar[first] = temp;
            first++;
            last--;
        }
        for (int i = 0; i < ar.length; i++) {
            System.err.println(ar[i]);
            
        }



        // for (int i = n-1; i >=0; i--) {
        //     System.out.println(ar[i]);
        // }

    }

    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        int arr[] = { 1, 2, 3, 4, 5 };
        arr(arr/* ,n*/);



    }
}
