// // 
// class Loop{
//     public static void main(String[] args){
//         java.util.Scanner sc = new java.util.Scanner(System.in);
//         System.out.print("Enter a year: ");
//         int year = sc.nextInt();
//         if(year%4==0 && (year%100!=0 || year%400==0)){
//             System.out.println(year+" is a leap year.");
//         }else{
//             System.out.println(year+" is not a leap year.");
//         }
//     }
// }
class Loop{
    public static void main(String[]args){
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Enter no of items: ");
        int n=sc.nextInt();
        double[]items=new double[n];
        double sum=0;
        System.out.println("Enter the items: ");
        for(int i=0;i<n;i++){
            items[i]=sc.nextDouble();
            sum+=items[i];
        }
        double average=sum/n;
        

    }
}