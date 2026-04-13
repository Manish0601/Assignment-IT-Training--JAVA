public class MiddleWay {
    public static int[] middleWay(int[] a, int[] b) {
        int[] midArrayElements=new int[2];
        midArrayElements[0]=a[1];
        midArrayElements[1]=b[1];
        return midArrayElements;


    }

    public static void main(String[] args) {
        int[] a={1,2,3};
        int[] b={4,5,6};
        int[] res=middleWay(a,b);
        for(int arr:res){
            System.out.println(arr+" ");
        }
    }
}
