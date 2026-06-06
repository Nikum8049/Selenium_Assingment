package Pattern;

public class NumberPattern_01 {
    public static void main(String[] args) {
/*
        2
        34
        456
        5678
        678910
                */


        int lines = 5;
        int startCount = 1;

        for(int j=1;j<=lines;j++)
        {
            for(int i=1;i<=startCount;i++)
            {
                System.out.print(j+i);
            }
            System.out.println();
            startCount++;
        }
    }
}
