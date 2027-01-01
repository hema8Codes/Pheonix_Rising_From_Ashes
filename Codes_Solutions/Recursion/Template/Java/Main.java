
import java.util.*;

public class Main {

    // Recursive method
    static void printNumbers(int n) {

        // Base case
        if (n == 0) {
            return;
        }

        System.out.println(n);

        // Recursive call
        printNumbers(n - 1);
    }

    static void solve(Scanner sc) {

        int n = sc.nextInt();

        printNumbers(n);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        solve(sc);

        sc.close();
    }
}



// import java.io.*;
// import java.util.*;

// public class Main {

//     static void solve(BufferedReader br, PrintWriter out)
//             throws IOException {

//         int n = Integer.parseInt(br.readLine().trim());

//         // Write your algorithm

//         out.println(n);
//     }

//     public static void main(String[] args)
//             throws IOException {

//         BufferedReader br = new BufferedReader(
//             new InputStreamReader(System.in)
//         );

//         PrintWriter out = new PrintWriter(
//             new BufferedWriter(
//                 new OutputStreamWriter(System.out)
//             )
//         );

//         solve(br, out);

//         out.flush();
//     }
// }
