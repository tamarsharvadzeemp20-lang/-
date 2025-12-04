//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main (String [] args) {
        printName ();
        printLastName();
        printFood("Achma");
        printFood("seafood");
        printProductAndPrice("house", 500000);
        System.out.println(sum(86,10,45));
        income(11);
        income(30);
        income(98);
        sum(34,2.9);


    }
    static void printName() {
        System.out.println("my name is Tamar");
    }
    static void printLastName () {
        System.out.println("my last name is Sharvadze");
    }
    static void printFood (String food) {
        System.out.println("my favourit food is " + food);
    }
    static void printProductAndPrice (String product , int price) {
        System.out.println("if you buy " + product + " it will cost you not less then " +price + "$");
    }

    static int sum(int x, int y, int z) {
                   return  x+y-z;
    }
    static void income (int age) {
        if (age < 18) {
            System.out.println("თქვენ არ გაქვთ სამსახური, შესაბამისად არ გაქვთ შემოსავალი");
        } else if (age >= 18 && age <= 70) {
            System.out.println("თქვენი შემოსავალი სავარაუდოდ შეადგენს 1000+ ლარს");
        } else {
            System.out.println("თქვენი მთავარი შემოსავლის წყარო არის პენსია");
        }
    }
    static void sum (int x, double y) {
        System.out.println(x * y);
    }
}