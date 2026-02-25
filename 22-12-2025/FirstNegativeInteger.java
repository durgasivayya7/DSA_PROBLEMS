import java.util.Scanner;

class FirstNegativeInteger {

    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the array : ");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter the elements of the array : ");
        for(int i=0;i<n;i++){
            a[i] = sc.nextInt();
        }

        System.out.println("Enter the size of the window (k): ");
        int k = sc.nextInt();

        int res[] = new int[n-k+1];
        for(int i=0;i<n-k+1;i++){
            for(int j=i;j<i+k;j++){
                if(a[j]<0){
                    res[i] = a[j];
                    break;
                }
                else{
                    res[i] = 0;
                }
            }
        }

       for(int i = 0 ; i < res.length ; i++){
           System.out.print(res[i] + " ");
       }


       sc.close();

       

    }
}