import java.util.Scanner;
class SearchElement{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a[] = {10, 20, 30, 40, 50};
        System.out.print("Enter element to search: ");
        int key = sc.nextInt();
        int i;
        for (i = 0; i < a.length; i++){
            if (a[i] == key) {
                System.out.println("Element found at position " + (i + 1));
                break;
            }
        }
        if (i == a.length){
            System.out.println("Element not found");
        }
    }
}