import java.util.HashMap;
import java.util.Scanner;

public class RomanToInteger {
    public static int RtI(String s){
        HashMap<Character, Integer> Roman = new HashMap<>();

        Roman.put('I', 1);
        Roman.put('V', 5);
        Roman.put('X', 10);
        Roman.put('L', 50);
        Roman.put('C', 100);
        Roman.put('D', 500);
        Roman.put('M', 1000);

        int Integer = 0;

        for(int i =0; i< s.length(); i++){
            if (i< s.length() - 1 && Roman.get(s.charAt(i)) < Roman.get(s.charAt(i+1))){
                Integer -= Roman.get(s.charAt(i));
            }
            else{
                Integer += Roman.get(s.charAt(i));
            }
        }
        return  Integer;
    }

    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Roman number: ");
        String s = sc.nextLine();

        System.out.println(RtI(s));

        sc.close();
    }
}
