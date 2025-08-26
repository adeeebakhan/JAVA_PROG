package Arrays;

public class MIN_MAX_NUM {
    public static int numbers(int num[]){
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for(int i=0; i<num.length; i++){
            if(num[i]>max){
                max = num[i];
            }if(num[i]<min){
                min=num[i];
            }
        }
        System.out.println("Smallest number: "+min);
        return max;
    }
    public static void main(String[] args){
        int num[] = {2, 5, 7, 9, 3, 6, 1};

        int largest = numbers(num);
        System.out.println("largest number: " + largest);
    }
}
