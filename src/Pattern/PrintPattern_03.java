package Pattern;

public class PrintPattern_03 {
    public static void main(String[] args) {
/*
        1
        1 0
        1 0 1
        1 0 1 0
        1 0 1 0 1
*//*
        for(int i=1;i<=5;i++)
                {
                    for(int j=1;j<=i;j++)
                    {
                        if(j%2==1)
                        {
                            System.out.print("1 ");
                        }
                        else
                        {
                            System.out.print("0 ");
                        }
                    }
                    System.out.println(" ");
                }*/







/*
        0
        0 1
        0 1 0
        0 1 0 1
        0 1 0 1 0
*/
/*
        for(int i=1;i<=5;i++)
        {
            for(int j=1;j<=i;j++)
            {
                if(j%2==1)
                {
                    System.out.print("0 ");
                }
                else
                {
                    System.out.print("1 ");
                }
            }
            System.out.println(" ");
        }*/

       /* int lines = 5;
        int startCount = 1;

        for(int j=1;j<=lines;j++)
        {
            for(int i=1;i<=startCount;i++)
            {
                System.out.print(i%2);
            }
            System.out.println();
            startCount++;
        }*/


/*
        0
        10
        010
        1010
        01010

        int lines = 5;
        int startCount = 1;

        for(int j=1;j<=lines;j++)
        {
            for(int i=1;i<=startCount;i++)
            {
                if(j%2==i%2)
                {
                    System.out.print("0");
                }
                else
                {
                    System.out.print("1");
                }
            }
            System.out.println();
            startCount++;
        }*/

        int lines = 15;
        int starCount = lines;
        for(int j=1;j<=lines;j++)
        {
            for(int i=1;i<=starCount;i++)
            {
                System.out.print("*");
            }
            System.out.println();
            starCount--;
        }
    }
}
