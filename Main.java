// public class Main{
//     public static void main(String[] args){
//          for(int i=1;i<=4;i++){
//             for(int j=1;j>=4;j++){
//                 System.out.print("*");
//             }
//              System.out.println();
//          }
        
//     }
// 
// public class Main{
//        public static void main(String[] args){
//         int n=5;
//         for(int i=1;i<=n;i++){
//               for(int j=1;j<n-i+1;j++){
//                    System.out.print("*");

//               }
//               System.out.println();
//         }

//        }
// }

// public class Main{
//     public static void main(String[] args){
//         for(int i=1;i<=4;i++){
//             for(int j=1;j<=i;j++){
//               System.out.print(j);
//             }
//           System.out.println();
//         }

//     }
// }

// public class  Main{
//     public static void main(String[] args){
//         int n=5;
//         char ch='A';
//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=i;j++){
//                 System.out.print(ch);
//                 ch++;
//             }
//             System.out.println();
//         }
//     }
// }


// public class Main{

//     public static int sum(int a, int b){
//         int add=a+b;
//         return add;
//     }
    
//      public static void main(String[] args){
//              sum(10,20);
        // int c=10;
        // int d=20;
        // int s=sum(c,d);
        // System.out.println(s);


//      }
// }

public class Main{

    public static int swap(int a,int b){
        int temp=a;
        int a=b;
        int b=temp;
       return a,b;
    }

    public static void main(String[] args){
       swap(2,5)
    }
}