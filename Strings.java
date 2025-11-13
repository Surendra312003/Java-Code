import java.util.*;

public class Strings {
    public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in); 
//         String str1 = sc.nextLine();  // it take full length sentences
//         //System.out.println(str1);

        
//         // palindrome //
//         String palin = str1;
//         int n = str1.length();
//         for (int i = 0; i < n / 2; i++) {
//             if (str1.charAt(i) == str1.charAt(n - i - 1)) {
//             }
//             if (palin ==str1) {
//                  System.out.println("palindrome");
//             }
//              else {
//                 System.out.println("not palindrome");
//             }
//         }




// //concatenation//
// String fs_1="suri";
// String fs_2="suri";
// String total=fs_1+"@"+fs_2;//
// System.out.println(total.length());//

// charAt//
/*
 * for(int i=0;i<total.length();i++){
 * System.out.println(total.charAt(i));
 * }
 * System.out.println(total.charAt(4));
 */

// compareTo//
String fs_1 = "suri";
String fs_2 = "veno";

  if(fs_1.compareTo(fs_2)==0)
  {
  System.out.println("strings are equal");
 }
  else
  {
  System.out.println("strings are not equal");
  }
 

/*
 * if(new String("suri")==new String("suri")){
 * System.out.println("equal");}
 * else
 * {
 * System.out.println("not equal");
 * }
 */

// sub string//
// String name="surendra babu";
// String sentence=name.substring(5,name.length());
// System.out.println(sentence);

}

}
