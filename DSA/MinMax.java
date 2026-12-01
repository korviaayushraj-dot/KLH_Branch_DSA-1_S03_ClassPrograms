//write a java prgm to calculate max element and min element in the array using methods
class MinMax{
    static void calculate(int a[]){
        int max = a[0];
        int min = a[0];
        for(int i = 1; i < a.length; i++){
            if(a[i] > max)
                max = a[i];
            if(a[i] < min)
                min = a[i];
        }
        System.out.println("Maximum = " + max);
        System.out.println("Minimum = " + min);
    }
    public static void main(String args[]){
        int a[] = {10, 20, 5, 40, 15};
        calculate(a);
    }
}