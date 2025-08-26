package Arrays;

public class arg_func {
    public static void update(int marks[]){
        for(int i=0; i< marks.length; i++){
            marks[i] = marks[i] + 2;
        }
    }
    public static void main(String[] args){

        // arrays by reference
        int marks[] = {98, 97, 96, 95};
        update(marks);

        for(int i=0; i<marks.length; i++){
            System.out.println(marks[i]+" ");
        }
    }
}
