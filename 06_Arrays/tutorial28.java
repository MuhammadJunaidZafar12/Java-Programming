//multidimention arrays

public class tutorial28 {
    public static void main(String[] args) {
        // int []marks;//1 dimention array
        int [][]flat;//A 2D array
        flat =new int[2][3];
        flat[0][0]=101;
        flat[0][1]=102;
        flat[0][2]=103;
        flat[1][0]=201;
        flat[1][1]=202;
        flat[1][2]=203;
        System.out.println("Printing using for loop in 2D array:");
        for(int i=flat.length-1;i>=0;i--)
        {
            for(int j=flat[i].length-1;j>=0;j--)
            {
                System.out.print(flat[i][j]);
                System.out.print(" ");
            }
            System.out.print("\n");
        }
    }
}
