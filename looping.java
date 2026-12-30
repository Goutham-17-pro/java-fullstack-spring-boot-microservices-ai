// basic and common program to understanding coomon codes

// class looping{
//     public static void main(String[] args) {

//         for (int i = 1; i <= 10; i++) {
//             System.out.println(i);
//         }

//     }
// }


// under standing the program logics for *

// class looping {
//     public static void main(String[] args) {

//         for (int i = 1; i <= 4; i++) {

//             for (int j = 1; j <= 4; j++) {
//                 System.out.print("* ");
//             }

//             System.out.println();
//         }
//     }
// }

class Pattern2 {
    public static void main(String[] args) {

        for (int i = 1; i <= 5; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}

