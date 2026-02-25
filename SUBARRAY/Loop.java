// // // // // // // // // // // import java.util.Scanner;
// // // // // // // // // // // import java.util.*;

// // // // // // // // // // // public class Loop {
// // // // // // // // // // //     public static void main(String args[]) {

// // // // // // // // // // //         Scanner sc = new Scanner(System.in);
// // // // // // // // // // //         // System.out.println("enter yout name:");
// // // // // // // // // // //         // String name = sc.next();
// // // // // // // // // // //         // for(int i=0;i<=5;i++){
// // // // // // // // // // //         //     System.out.println(name);
// // // // // // // // // // //         // }

// // // // // // // // // // //         // System.out.println("number:");
// // // // // // // // // // //         // int n = sc.nextInt();

// // // // // // // // // // //         // System.out.println("name is:" + name);
// // // // // // // // // // //         // System.out.println("number is :" + n);
// // // // // // // // // // //         // sc.close();
// // // // // // // // // // //         System.out.println("enter your age;");
// // // // // // // // // // //         int age= sc.nextInt();
// // // // // // // // // // //         if(age>=18){
// // // // // // // // // // //             System.out.println("you are eligible");
// // // // // // // // // // //         }
// // // // // // // // // // //         else{
// // // // // // // // // // //             System.out.println("you are not eligible");
// // // // // // // // // // //     }
// // // // // // // // // // //     System.out.println(age);
// // // // // // // // // // //     sc.close();
// // // // // // // // // // //     }

// // // // // // // // // // // }
// // // // // // // // // // // // import java.util.Scanner;

// // // // // // // // // // // // public class Loop {
// // // // // // // // // // // // public static void main(String args[]) {

// // // // // // // // // // // // Scanner sc = new Scanner(System.in);

// // // // // // // // // // // // System.out.print("Enter your name: ");
// // // // // // // // // // // // String name = sc.nextLine(); // Read String input

// // // // // // // // // // // // System.out.println("Name: " + name);

// // // // // // // // // // // // sc.close();
// // // // // // // // // // // // }
// // // // // // // // // // // // }
// // // // // // // // // // // import java.util.*;
// // // // // // // // // // // import java.util.Scanner;
// // // // // // // // // // // public class Loop{
// // // // // // // // // // //     public static void main(String args[]){
// // // // // // // // // // //         int max=0;
// // // // // // // // // // //         int[] arr={1,2,3,4,5};
// // // // // // // // // // // //         for(int i=0;i<arr.length;i++){

// // // // // // // // // // // //                 if(arr[i]>max){
// // // // // // // // // // // //                     max+=arr[i];
// // // // // // // // // // // //                     System.out.println(max);
// // // // // // // // // // // //                 }

// // // // // // // // // // // //             }

// // // // // // // // // // // //         }

// // // // // // // // // // // //     }
// // // // // // // // // // // import java.util.Scanner;

// // // // // // // // // // // public class Loop {
// // // // // // // // // // //     public static void main(String args[]) {

// // // // // // // // // // //         Scanner sc = new Scanner(System.in);

// // // // // // // // // // //         System.out.println("Enter the number of elements:");
// // // // // // // // // // //         int num = sc.nextInt();

// // // // // // // // // // //         int[] arr = new int[num];

// // // // // // // // // // //         System.out.println("Enter the elements:");

// // // // // // // // // // //         for (int i = 0; i < num; i++) {
// // // // // // // // // // //             arr[i] = sc.nextInt();
// // // // // // // // // // //         }

// // // // // // // // // // //         int max = Integer.MIN_VALUE;   // Declare OUTSIDE loop

// // // // // // // // // // //         for (int i = 0; i < num; i++) {
// // // // // // // // // // //             if (arr[i] > max) {
// // // // // // // // // // //                 max = arr[i];
// // // // // // // // // // //             }
// // // // // // // // // // //         }

// // // // // // // // // // //         System.out.println("Maximum element is: " + max);

// // // // // // // // // // //         sc.close();
// // // // // // // // // // //     }
// // // // // // // // // // // }
// // // // // // // // // // import java.util.*;

// // // // // // // // // // public class Loop {
// // // // // // // // // //     public static void main(String args[]) {
// // // // // // // // // //         int sum = 0;

// // // // // // // // // //         int arr[] = { 1, 2, 3, 4, 5 };
// // // // // // // // // //         for (int i = 0; i < arr.length; i++) {

// // // // // // // // // //                 sum+= arr[i];

// // // // // // // // // //             }
// // // // // // // // // //             System.out.println(sum);
// // // // // // // // // //         }

// // // // // // // // // //     }
// // // // // // // // // import java.util.*;

// // // // // // // // // public class Loop {
// // // // // // // // //     public static void main(String args[]) {
// // // // // // // // //         Scanner sc = new Scanner(System.in);
// // // // // // // // //         int largest = Integer.MIN_VALUE;
// // // // // // // // //         int secondLargest = Integer.MIN_VALUE;
// // // // // // // // //         System.out.println("Enter the number of elements:");
// // // // // // // // //         int n = sc.nextInt();
// // // // // // // // //         int arr[] = new int[n];
// // // // // // // // //         System.out.println("Enter the elements:");
// // // // // // // // //         for (int i = 0; i < n; i++) {
// // // // // // // // //             arr[i] = sc.nextInt();
// // // // // // // // //         }
// // // // // // // // //         for (int i = 0; i < arr.length; i++) {
// // // // // // // // //             if (arr[i] > largest) {
 
// // // // // // // // //                 secondLargest = largest;
// // // // // // // // //                 largest = arr[i];
// // // // // // // // //             }
// // // // // // // // //             if (arr[i] > secondLargest && arr[i] != largest) {
// // // // // // // // //                 secondLargest = arr[i];
// // // // // // // // //             }
// // // // // // // // //         }
// // // // // // // // //         System.out.println("second largest is:" + secondLargest);
// // // // // // // // //     }
// // // // // // // // // }
// // // // // // // // class Loop{
// // // // // // // // //     public static void main(String args[]){
// // // // // // // // //         System.out.println("java learning");

// // // // // // // // //     }
// // // // // // // // }
// // // // // // // // import java.util.*; 
// // // // // // // // class Loop{
// // // // // // // //     public static void main(String[] args){
// // // // // // // //         // Scanner sc =new Scanner(System.in);
// // // // // // // //         // System.out.print("enter the three numbers");
// // // // // // // //         // double number1=sc.nextDouble();
// // // // // // // //         // double number2=sc.nextDouble();
// // // // // // // //         // double number3=sc.nextDouble();
// // // // // // // //         // double average=(number1+number2+number3)/2;
// // // // // // // //         // System.out.println("average is:"+average);
// // // // // // // //         // sc.close();
// // // // // // // //         int i=10;
// // // // // // // //         int k=i+10;
// // // // // // // //         int j=k+1;
// // // // // // // //         int z=i+k+j;
// // // // // // // //         System.out.println(z);


// // // // // // // //     }
// // // // // // // // }
// // // // // // // // import java.util.Scanner;
// // // // // // // // class Loop{
// // // // // // // //     public static void main(String[] args) {
// // // // // // // //         int  number1 =(int)(System.currentTimeMillis() % 10);
// // // // // // // //         int number2= (int)(System.currentTimeMillis() / 7 %10);
// // // // // // // //         Scanner sc = new Scanner(System.in);
// // // // // // // //         System.out.print("what is"+ number1 + number2+"?");
// // // // // // // //         int number = sc.nextInt();
// // // // // // // //         System.out.println(number1+"+"+number2+answer+"is"(number1+number2==answer));


// // // // // // // //     }
// // // // // // // // }
// // // // // // //  import java.util.Scanner;
 
// // // // // // //   public class AdditionQuiz {
// // // // // // //   public static void main(String[] args) {
// // // // // // //  int number1 = (int)(System.currentTimeMillis() % 10);
// // // // // // //   int number2 = (int)(System.currentTimeMillis() / 7 % 10);
// // // // // // //   // Create a Scanner
// // // // // // //   Scanner input = new Scanner(System.in);
 
 

// // // // // // //  System.out.print(
// // // // // // //  "What is " + number1 + " + " + number2 + "? ");
// // // // // // // int number = input.nextInt();

// // // // // // // System.out.print(
// // // // // // //  number1 + " + " + number2 + " = " +  " is " +
// // // // // // //  (number1 + number2));
// // // // // // //  }
// // // // // // // }
// // // // // // class Loop{
// // // // // //     public static void main(String[] args){
// // // // // //         java.util.Scanner sc = new java.util.Scanner(System.in);
// // // // // //         System.out.print("enter the number:");
// // // // // //         int number=sc.nextInt();
// // // // // //         if(number%2==0&&number%3==0){
// // // // // //             System.out.println("number is divisible by 2 and 3");
// // // // // //         }
// // // // // //         if(number%2==0||number%3==0){
// // // // // //             System.out.println("number is divisible by 2 or 3");
// // // // // //         }
// // // // // //         if(number%2==0 ^ number%3==0){
// // // // // //             System.out.println("number is divisible by 2 or 3 but not both");
          
// // // // // //         }
        
// // // // // //     }
// // // // // // }
// // // // // class Loop{
// // // // //     public static void main(String[] args) {
// // // // //         java.util.Scanner sc =new java.util.Scanner(System.in);
// // // // //         System.out.println("enter the year:");
// // // // //         int year =sc.nextInt();
// // // // //         boolean isleapyear=(year%4==0&&year%100!=0)||(year%400==0);
// // // // //         System.out.println(year+"is a leap year"+isleapyear);
// // // // //     }
// // // // // }
// // // // class Loop{
// // // //     public static void main(String[] args){
// // // //         java.util.Scanner sc = new java.util.Scanner(System.in);
// // // //         System.out.println("enter the three numbers:");
// // // //         int x=sc.nextInt();
// // // //         int y=sc.nextInt();
// // // //         int z=sc.nextInt();
// // // //         String result=(x<y&&y<z)?"sorted":"not sorted";
// // // //         System.out.println(result);
       
// // // //     }
// // // // }
// // // class Loop{
// // //     public static void main(String[] args){
// // //         java.util.Scanner sc = new java.util.Scanner(System.in);
// // //         System.out.println("enter the number:");
// // //         int number=sc.nextInt();
// // //         for(int i=1;i<=10;i++){
// // //            System.out.println(number+"*"+i+"="+number*i);
// // //         }
// // //     }
// // // }
// // // class Loop{
// // //     public static void main(String[]args){
// // //         // char ch=(char)0xAB005A;
// // //         // System.out.println(ch);
// // //         int i=(int)'a'+2;
// // //         System.out.println(i);
// // //     }
// // // }
// // class Loop{
// //     public static void main(String[]args){
// //         java.util.Scanner sc = new java.util.Scanner(System.in);
// //         System.out.println("enter the String:");
// //         String str=sc.nextLine();
// //         int count=0;
// //         boolean inWord=true;
// //         for(int i=0;i<str.length();i++){
// //             if(str.charAt(i)==' '&&!inWord){
// //                 count++;
// //                 inWord=true;

// //             }
// //             else if(str.charAt(i)==' '){
// //                 inWord=false;
// //             }        }
// //         System.out.println("Number of words in the string: " + count);
// //     }
// // }
// // // public class Loop {
// // //     public static void main(String[] args) {
// // //         String str = "Geeks for Geeks is best";

// // //         // Remove extra spaces
// // //         str = str.trim();

// // //         if (str.isEmpty()) {
// // //             System.out.println(0);
// // //         } else {
// // //             String[] words = str.split("\\s+");  
// // //             System.out.println(words.length);
// // //         }
// // //     }
// // // }
// // class Loop{
// //     public static void main(String[] args) {
// //         String str="WELCOME";
// //         // String str1="java";
// //         // String s3=str+" "+str1;
// //         String s4=str.toLowerCase();
// //         // System.out.println(s3);
// //         // System.out.println(str.length());
// //         // System.out.println(str.charAt(0));
// //         System.out.println(s4);
// //     }
// class Loop{
//     public static void main(String[] args) {
//         String s1="hello siva";
//         String s2="hello sivayya";
//         if(s1.equals(s2)){
//             System.out.println("s1 and s2 are same");
//         }
//         else{
//             System.out.println("s1 and s2 are different");
//         }
//     }
// }
import java.util.Scanner;
  
  public class Loop {
  public static void main(String[] args) {
  Scanner input = new Scanner(System.in);
 
  // Prompt the user to enter two cities
  System.out.print("Enter the first city: ");
  String city1 = input.nextLine();
 System.out.print("Enter the second city: ");
 String city2 = input.nextLine();

 if (city1.compareTo(city2)<0)
 System.out.println("The cities in alphabetical order are " +
 city1 + " " + city2);
 else
 System.out.println("The cities in alphabetical order are " +
 city2 + " " + city1);
 }
 }