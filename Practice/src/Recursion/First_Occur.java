package Recursion;

public class First_Occur {
    //FIRST OCCURENCE
    public static int firstOccurence(int a[], int key, int i){
        if(i == a.length){
            return -1;
        }
        if(a[i]==key){
            return i;
        }
        return firstOccurence(a, key, i+1);
    }

    //LAST OCCURENCE
    public static int lastOccurence(int a[], int key, int i){
        if(i == a.length){
            return -1;
        }
        int isFound = lastOccurence(a,key,i+1);
        if(isFound == -1 && a[i] == key){
            return i;
        }
        return isFound;
    }

    public static void main(String[] args) {
        int a[] = {8,3,6,9,5,10,2,5,3};
        //System.out.println(firstOccurence(a,5,0));
        System.out.println(lastOccurence(a,5,0));

    }
}
