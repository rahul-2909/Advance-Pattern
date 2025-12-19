// public class half_pyramid_num {

//     public static void half_pyramid(int n) {
//         for (int i = 1; i <= n; i++) {
//             for (int j = 1; j <= n - i + 1; j++) {
//                 System.out.print(j+" ");
//             }
//             System.out.println();

//         }
//     }

//     public static void main(String[] args) {
//         half_pyramid(5);
//     }
// }

public class half_pyramid_num {

    public static void pattern(int n){
        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <=n-i; j++) {
            System.out.print(" ");
        }
        for (int j = 1; j <=i; j++) {
            System.out.print("*");
        }
                System.out.println();
        }
        }
        


    public static void main(String[] args) {
        pattern(4);
    }
}
