public class CommonEnd {
    public static boolean commonEnd(int[] a, int[] b) {
        if(a[0]==b[0] || a[a.length-1]==b[b.length-1]){
            return true;
        }else{
            return false;
        }

    }
    public static void main(String[] args) {
        int[] a={1,2,6,5};
        int[] b={1,2,5,3};
        System.out.println(commonEnd(a,b));
    }
}
