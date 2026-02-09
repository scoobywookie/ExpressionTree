import java.util.Scanner;

public class App
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        while(true) {
            System.out.println("Please enter prefix equation to be evaulated.");
            Etree etree = new Etree(input.next());
            System.out.println("= " + etree.evaluate());
        }
    }
}