package Sdet_Practice;

public class p1 {
    public static void main(String[] args) {
        int lines = 5;
        for (int r = 1; r <= lines; r++)
        {
            for (int c = lines; c > r; c--)
            {
                System.out.print("  ");
            }
            for (int s = 1; s <= r; s++)
            {
                System.out.print(" *");
            }
            System.out.println();
        }

    }
}
