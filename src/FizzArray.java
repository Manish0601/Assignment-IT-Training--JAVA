public class FizzArray {
    public static int[] fizzArray(int n) {
        int[] newArray=new int[n];
        for(int i=0;i<n;i++){
            newArray[i]=i;
        }
        return newArray;
    }

    public static void main(String[] args) {
        int n=10;
        int[] res=fizzArray(n);
        for(int a:res){
            System.out.print(a+" ");
        }
    }
}
